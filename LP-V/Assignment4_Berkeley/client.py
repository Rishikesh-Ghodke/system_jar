import socket
import time

def get_time():
    return time.time()

client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
client.connect(('localhost', 5000))

while True:
    msg = client.recv(1024).decode()

    if msg == "TIME":
        client.send(str(get_time()).encode())
    else:
        adjustment = float(msg)
        print("Adjust clock by:", adjustment)
        break

client.close()
