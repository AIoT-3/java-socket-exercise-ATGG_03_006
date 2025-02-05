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
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 12345;
        try (/* TODO: Scanner를 이용해 터미널 입력을 받을 객체와 서버와 통신할 소켓을 생성합니다. */) {

            // TODO: 출력을 위한 PrintStream을 생성합니다. PrintStream에 사용할 OutputStream은 소켓에서 얻어옵니다.

            while (!Thread.currentThread().isInterrupted()) {
                // TODO: Scanner 한줄씩 읽어
                // TODO: 소켓으로 전송합니다.
            }

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
