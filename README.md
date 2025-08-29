# IP Scanner (Java)
이 프로젝트는 지정된 IP 주소 범위 내에서 활성화된 네트워크 장치를 찾는 간단한 IP 스캐너입니다. 병렬 처리를 사용하여 여러 IP 주소를 동시에 스캔하므로 빠르고 효율적입니다.

#### 📜 기능
* **사용자 친화적 인터페이스**: 프로그램 실행 시 스캔할 IP 범위를 직접 입력받아 사용할 수 있습니다.

* **고성능 병렬 스캔**: 자바의 ExecutorService를 사용하여 여러 스레드에서 동시에 IP 연결을 확인합니다.

* **유연한 범위 설정**: IP 주소의 마지막 옥텟(octet) 범위를 지정하여 원하는 네트워크 구간만 스캔할 수 있습니다.

* **정적 메서드 활용**: 핵심 스캔 로직이 정적(static) 메서드로 구현되어 있어, 클래스 인스턴스 생성 없이 쉽게 접근하고 테스트할 수 있습니다.

#### 🚀 시작하기
📋 전제 조건
* Java Development Kit (JDK) 8 이상

* Gradle 빌드 도구 (프로젝트에 Gradle Wrapper(gradlew)가 포함되어 있어 별도 설치는 필요하지 않습니다.)

#### 🛠️ 빌드 및 실행
1. 프로젝트의 루트 디렉터리로 이동합니다.

2.아래 명령어를 사용하여 프로젝트를 빌드합니다.

```Bash

# Windows
gradlew.bat build

# macOS/Linux
./gradlew build
```
3. 빌드가 완료되면, 다음 명령어로 프로그램을 실행합니다. 프로그램이 IP 스캔 정보를 대화형으로 요청합니다.

```Bash

# Windows
gradlew.bat run

# macOS/Linux
./gradlew run
```

#### ✍️ 사용 예시
`run` 명령어를 실행하면, 다음과 같이 네트워크 정보를 입력하라는 메시지가 나타납니다.
```
IP 스캐너를 시작합니다.
스캔할 네트워크 접두사를 입력하세요 (예: 192.168.1.): 192.168.1.
스캔을 시작할 IP 주소의 마지막 옥텟을 입력하세요 (예: 1): 1
스캔을 마칠 IP 주소의 마지막 옥텟을 입력하세요 (예: 254): 254

--- 스캔을 시작합니다 ---
...
```

**⚙️ 코드 구조**
* `src/main/java/com/example/scanner/IpScanner.java`: IP 스캐너의 메인 소스 코드입니다. 사용자 입력과 스캔 로직을 포함합니다.

* `src/test/java/com/example/scanner/IpScannerTest.java`: 스캐너의 기능을 테스트하기 위한 Junit 테스트 코드입니다.

* `build.gradle`: 프로젝트의 의존성, 빌드 스크립트, 실행 설정을 정의하는 Gradle 빌드 파일입니다.

#### 🧪 테스트
프로젝트에 포함된 Junit 테스트 코드를 실행하여 IP 스캐너의 기능이 올바르게 작동하는지 확인할 수 있습니다.

```Bash
# Windows
gradlew.bat test

# macOS/Linux
./gradlew test
```