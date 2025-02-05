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

package com.nhnacademy;

import java.io.IOException;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 12345;

        Socket socket = null;

        try {
            // TODO: 소켓을 생성하면서 서버에 연결하세요.

            // 서버에 연결되어 소켓이 생성되면, 연결 정보를 출력합니다.
            System.out.printf("서버[%s:%d]에 연결되었습니다.%n", socket.getInetAddress().getHostAddress(), socket.getPort());
            // 확인을 위해 일정 시간 대기 합니다.
            Thread.sleep(10000);

        } catch (IOException e) {
            System.err.println("서버 연결 과정에서 오류가 발생하였습니다.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException ignore) {
                }
            }
        }
    }
}
