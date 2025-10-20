import socket

udp_client = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)

server_addr = ("127.0.0.1", 5002)
msg = input("Enter message to send: ")
udp_client.sendto(msg.encode(), server_addr)

response, _ = udp_client.recvfrom(1024)
print("Server response:", response.decode())

udp_client.close()
