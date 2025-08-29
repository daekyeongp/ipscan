package ipscan;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Scanner;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.InputMismatchException;

public class IpScanner {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("IP 스캐너를 시작합니다.");
            System.out.print("스캔할 네트워크 접두사를 입력하세요 (예: 192.168.1.): ");
            String networkPrefix = scanner.nextLine();

            System.out.print("스캔을 시작할 IP 주소의 마지막 옥텟을 입력하세요 (예: 1): ");
            int startIp = scanner.nextInt();

            System.out.print("스캔을 마칠 IP 주소의 마지막 옥텟을 입력하세요 (예: 254): ");
            int endIp = scanner.nextInt();

            int timeout = 1000; // 타임아웃 기본값 1초

            System.out.println("\n--- 스캔을 시작합니다 ---");
            System.out.println("대상: " + networkPrefix + startIp + " ~ " + networkPrefix + endIp);
            System.out.println("타임아웃: " + timeout + "ms");
            
            ConcurrentSkipListSet<String> activeIps = scanRange(networkPrefix, startIp, endIp, timeout);

            System.out.println("\n--- 활성 장치 발견 ---");
            if (activeIps.isEmpty()) {
                System.out.println("지정된 범위에서 활성 장치가 발견되지 않았습니다.");
            } else {
                activeIps.forEach(System.out::println);
            }

        } catch (InputMismatchException e) {
            System.err.println("오류: IP 범위는 유효한 숫자여야 합니다. 프로그램을 다시 시작해 주세요.");
        } catch (Exception e) {
            System.err.println("예기치 않은 오류가 발생했습니다: " + e.getMessage());
        }
    }

    /**
     * 특정 IP 범위 내에서 활성 IP를 스캔합니다.
     * @param networkPrefix 스캔할 네트워크의 접두사 (예: "192.168.1.")
     * @param startIp 스캔을 시작할 IP 주소의 마지막 옥텟
     * @param endIp 스캔을 마칠 IP 주소의 마지막 옥텟
     * @param timeout 타임아웃 시간 (밀리초)
     * @return 활성 IP 주소의 집합
     */
    public static ConcurrentSkipListSet<String> scanRange(String networkPrefix, int startIp, int endIp, int timeout) {
        ExecutorService executorService = Executors.newFixedThreadPool(50);
        ConcurrentSkipListSet<String> activeIps = new ConcurrentSkipListSet<>();

        for (int i = startIp; i <= endIp; i++) {
            final String ip = networkPrefix + i;
            executorService.submit(() -> {
                try {
                    if (InetAddress.getByName(ip).isReachable(timeout)) {
                        System.out.println("활성 장치 발견: " + ip);
                        activeIps.add(ip);
                    }
                } catch (IOException e) {
                    // 예외 처리 (로깅 등)
                }
            });
        }

        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(2, TimeUnit.MINUTES)) {
                System.err.println("스캔 시간이 초과되었습니다.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("스캔이 중단되었습니다.");
        }
        return activeIps;
    }
}