<img src="./process.png">



## How to View and check the Process

If you want the exact cloud-based experience:
1. Open AWS EC2 Console(https://console.aws.amazon.com/ec2/?utm_source=chatgpt.com).
2. Launch an Ubuntu EC2 instance.
3. Select the instance.
4. Click Connect.
5. Choose EC2 Instance Connect.
6. Click Connect.


https://054814717769-qhj2arlq.ap-southeast-2.console.aws.amazon.com/ec2-instance-connect/ssh/home?region=ap-southeast-2&connType=standard&instanceId=i-0232db7508f59deee&osUser=ubuntu&sshPort=22&addressFamily=ipv4

Use this above instance for practice

switch to root 

```
sudo su -
```
![alt text](image.png)


our commands also coming in process because it is a `shell command` so it is a process that is running

```
ps
```
for checking in ec2 instance 
```
ps aux
```
will give u lot of `linux processes`

`|` , it is called as `Pipe`

`Pipe` --> Will take the output of first command and forward that to the second command

```
ps aux | nl
```
`nl` is  `number of lines`
```
ps aux | wc -l
``` 

Other way to check processes

``` bash
ps -ef
```

in `aux` we can see the CPU utlization and memory utlisation which is not available in `-ef`

## About Kill, stop and Resume the Process

Some application might hang the entire system that time we will `kill` some process 

``` bash
kill pid_process
```

``` bash
ps aux | grep java | grep -v grep
```

`grep` --> Linux command used to `search` for `specific text` or `patterns` in files or command output.

grep -v is to remove the same grep code we are typing because that is also a process

#### Easy ways to remember:

- `grep` = Search
- `-i` = Ignore case
- `-n` = Line numbers
- `-v` = Invert / exclude
- `-c` = Count
- `-r` = Recursive  

`💡 DevOps tip:` `grep` is extremely useful for finding `ERROR`, `WARN`, `Exception`, and other messages in application logs.

if `kill process_id` is not deleting the process when u try `ps aux`

use below command 

``` bash
kill -9 4040
```
It will forcefully `delete` the process

Thread dumps or logs for the process are taken using the below command

``` bash
kill -3 4040
```

Temporarily stop the process 

``` bash
kill -STOP 4048
```

To continue the process

``` bash
kill -CONT 4048
```

## How to prioritize and de prioritize the process ?

``` bash
renice -n 10 -p 4048
```

## nice and renice Commands

| Command | Purpose |
|---|---|
| `nice -n 10 command` | `Start` a `new process` with nice value 10 |
| `renice -n 10 -p 4048` | `Change priority` of an existing process (PID 4048) |

**Nice Value:**
- Range: `-20` to `19`
- `-20` = Highest priority
- `0` = Default priority
- `19` = Lowest priority

``` bash
nice -n 10 java -jar app.jar
```

#### Remember:
|Option|	Meaning|
|---|---|
|`-n`	|Specify nice value|
|`-p`	|Specify process ID|

Below is important points
## Check Process Priority

### ps -p 4048 -o pid,ni,comm

Displays specific information about a running process.

| Part | Meaning |
|---|---|
| `ps` | Process status |
| `-p` | Specify process ID |
| `4048` | Process ID (PID) |
| `-o` | Select output columns |
| `pid` | Process ID |
| `ni` | Nice value |
| `comm` | Command name |

**Example:**
```bash
ps -p 4048 -o pid,ni,comm
```

**Output:**
```text
 PID  NI COMMAND
4048  10 java
```

Special processes on the linux server(`services`)

`services` --> Background running process which starts at the boot of the server

#### Examples

- process --> java app, python app, shell script  
- Services --> Webserver

#### How to list services ?

``` bash
systemctl list-units --type=service
```    
## systemd

- `systemd` = System and Service Manager in Linux.
- Manages services and system startup.
- Starts, stops and restarts services.
- Usually runs as PID 1.

## systemctl

- `systemctl` = Command-line tool used to communicate with systemd.
- Used to manage Linux services.

| Command | Purpose |
|---|---|
| `systemctl status ssh` | Check service status |
| `systemctl start ssh` | Start service |
| `systemctl stop ssh` | Stop service |
| `systemctl restart ssh` | Restart service |
| `systemctl enable ssh` | Start automatically at boot |
| `systemctl disable ssh` | Disable automatic startup |
| `systemctl list-units --type=service` | List loaded services |

**Remember:**
- `systemd` = Manager
- `systemctl` = Tool to manage it