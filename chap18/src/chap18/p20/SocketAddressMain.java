package chap18.p20;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

public class SocketAddressMain {

	public static void main(String[] args) throws UnknownHostException {
		// www.naver.com 도메인명으로 InetAddress 객체생성
		InetAddress ia1= InetAddress.getByName("www.naver.com");
		// port번호 부여 : (0~1023 예약) 2000
		int port = 2000;
		// InetAddress + port => InetSocketAddress 생성할 수 있다.
		InetSocketAddress isa1 = new InetSocketAddress(ia1, port);
		InetSocketAddress isa2 = new InetSocketAddress(2000);
		InetSocketAddress isa3 = new InetSocketAddress("www.naver.com",3000);
		System.out.printf("%s \n",isa1.toString());
		System.out.printf("%s \n",isa2.toString());
		System.out.printf("%s \n",isa3.toString());
		
		//4.InetSocketAddress 객체로 주소, 도메인명, 포트번호를 가져올수 있느냐.
		//www.naver.com/223.130.192.248:3000 =>isa3
		System.out.printf("getAddress(): %s \n",isa3.getAddress());
		System.out.printf("getAddress(): %s \n",isa3.getHostName());
		System.out.printf("getAddress(): %s \n",isa3.getPort());
		
	}

}
