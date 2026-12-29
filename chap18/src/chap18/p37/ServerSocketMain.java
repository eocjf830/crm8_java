package chap18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketMain {

	public static void main(String[] args) throws IOException {
		ServerSocket serverSocket = null;
		Socket socket = null;
		System.out.printf("<<서버>>\n");
		
		try {
			// 1.서버소켓(전화기)을 만든다. 누구든지 서버가 허용한 10000 요청한 클라이언트와 대화가능한 전화기
			serverSocket = new ServerSocket(10000);
			
			//2.클라이언트전용서버소켓을 생성한다. accpet() : 대화를 접속할때 무한대기,접속요청이 수락이되면 소켓 생성
			socket = serverSocket.accept();
			System.out.printf("클라이언트접속성공 접속대기\n");
			System.out.printf("클라이언트주소:%s,포트번호:%d\n", socket.getInetAddress(), socket.getPort());
			
			// 2. 송수화기를 만든다
			// 수화기(네트워크속도차이때문에 : 버퍼링을 설치된 수화기)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			// 송화기
			DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
			// 3. 대화를 나누는 프로토콜(1.송신자 : 안녕하세요. 2.수신자 : 받음, 3.수신자: 어서오세요, 4.송신자: 받음
			// 1. 송신자 : 안녕하세요. System.out.println() : 1024바이트 모여서 한번에 간다.
			String message = dis.readUTF(); //무한대기
			System.out.printf("클라이언트보낸메세지 : %s\n",message);
			
			dos.writeUTF("어서오세요");
			dos.flush();//바로 보내는기능
			//4.서버수신자 : 받음
			
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (serverSocket != null) {
				serverSocket.close();
			}
			if (socket != null) {
				socket.close();
			}
		}
	}
}
	