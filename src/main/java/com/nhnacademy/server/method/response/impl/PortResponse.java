/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.server.method.response.impl;

import com.nhnacademy.server.method.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Slf4j
public class PortResponse implements Response {
    private final static String METHOD = "port";

    @Override
    public String getMethod() {
        return METHOD;
    }

    @Override
    public String execute(String value) {
        /* TODO#1 OS로부터 오픈되어 있는 Prot를 조회후 반환 합니다.
         - value(port) 에 값이 존재 하지 않는다면 열려있는 모든 port를 반환 합니다.
         - value(port) 값이 존재 한다면 해당 port에 해당되는 값을 반환 합니다.
         - 다음과 같은 형식으로 반환 됩니다.
        TCP *:49742
        TCP *:49742
        TCP *:7000
        TCP *:7000
        TCP *:5000
        TCP *:5000
        TCP *:7797
        TCP *:7797
        TCP *:55920
        TCP 127.0.0.1:16105
        TCP 127.0.0.1:16115
        TCP 127.0.0.1:16107
        TCP 127.0.0.1:16117
        TCP *:19875
        TCP 127.0.0.1:19876
        TCP 127.0.0.1:63342
        TCP 127.0.0.1:52304
        TCP *:8888
        TCP 127.0.0.1:64120
        TCP 127.0.0.1:3376
        TCP 127.0.0.1:62451
        TCP 127.0.0.1:64913
        */

        StringBuilder sb = new StringBuilder();

        try {
            // 맥북(macOS)에서 포트 정보를 조회하기 위한 lsof 명령어 설정
            // -i: 인터넷 주소와 관련된 파일 리스트 출력
            // -P: 포트 번호를 이름이 아닌 숫자로 표시
            // -n: 호스트 이름을 숫자로 표시
            ProcessBuilder pb = new ProcessBuilder("lsof", "-Pi", "-n", "-sTCP:LISTEN");
            Process process = pb.start();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                // 첫 번째 라인(헤더) 건너뛰기
                reader.readLine();

                while ((line = reader.readLine()) != null) {
                    // lsof 결과에서 필요한 정보(프로토콜, 주소:포트) 추출
                    // 예: "COMMAND PID USER FD TYPE DEVICE SIZE/OFF NODE NAME"
                    String[] parts = line.split("\\s+");
                    if (parts.length >= 9) {
                        String networkInfo = parts[8]; // 예: *:49742 또는 127.0.0.1:16105
                        String protocol = parts[7];    // TCP 또는 UDP

                        String entry = protocol + " " + networkInfo;

                        // value(port)가 비어있거나, 해당 포트 번호를 포함하고 있는 경우만 추가
                        if (value == null || value.isEmpty() || networkInfo.endsWith(":" + value)) {
                            sb.append(entry).append("\n");
                        }
                    }
                }
            }
            process.waitFor();
        } catch (Exception e) {
            return "Error retrieving port information: " + e.getMessage();
        }

        return sb.toString().trim();
    }
}

