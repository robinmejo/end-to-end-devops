All the commands im using

``` powershell
docker exec -it ubuntu-container bash
```
Get Container ID from powershell

``` powershell
docker ps
```

Starting it 

``` powershell
docker exec -it 3e548b2fb814 /bin/bash
```




``` powershell
root@ubuntu-dev:/#
```

`root` - root User or admin user  
`ubuntu-dev` --> it is like robinmejo.m  under Admin user or hostname  
`:` --> it is just a separator not much thing  
`/` --> path or present working directory  


When we learned about Hardware we learned about File system , 


in File system -> For storage we have a parent or root location that is `/` (Slash path) default location 


like Google Drive we get naa 

in other place it may change like in EC2 instances and al

in ec instance we have like this below 

``` powershell
ubuntu@hostname:~$
```

`~` --> it is called as tilt so it is the home directory which is --> /home/ubuntu

## Key takeaways

1. `root` — current username in the example.
2. `ubuntu-dev` — hostname of the container.
3. `/` — root directory of the Linux filesystem.
4. `~` — shorthand for the current user's home directory.
5. `#` — root shell prompt.
6. `$` — normal-user shell prompt.

**Remember:** The root directory `/` is not the same as the root user `root`. One is a filesystem location; the other is a Linux user account.


<img src="./usermanagement.png" alt="User management" width="700">


**Command to list the files** 
``` powershell
ls -ltr
```
``` powershell
ls /lib/ -ltr
```

`ls -ltr` displays the contents of `/lib/` that are visible in your Linux filesystem. It doesn't show only a fixed number of entries.

```
ls -la /lib/
```
Shows all entries, including hidden ones (. and ..).

```
ls -ltr /lib/*/
```
Lists the contents of the immediate subdirectories (where the shell expands the pattern).

To create new folder

``` powershell
mkdir test
```

in EC2 instance what  to do to go to root
```
sudo su -
```
```
cd /
```
To see sbin

```
ls /sbin/
```

inside this we will see something like useradd

```
useradd robin
```

To go inside the user
```
su robin
```

press `Ctrl + D` to get back to the root user

- `ls` – List files and directories.  
- `-l` – Long listing format (permissions, owner, size, date, etc.).  
- `-t` – Sort by modification time (newest first).  
- `-r` – Reverse the order.  


## bin Commands ##  

Initially see like this to see all bin commands which are `Non Admininstrative`

```
ls bin
```
then go to root

```
date
```

`sbin` is a shortcut for `usr/sbin`  


`srv` - Webserver Folder  

```
cd /
```
It will take me to the root directory


`mnt` - mount  
initially we will take some temporary or permanent disk of 30gb and mount to 20gb where it is already full

`var` -Var 
For storing log files, or maybe some third party libraries 

### Important point to note ###  

There are 2 commands to create a user  
1. `adduser`
2. `useradd`

`Note:` `useradd` creates user but not create home directory

Use 

```
apt install adduser
``` 
to install adduser


1. If you're still at New password:
- Press `Ctrl + U` to clear the password input.

Linux intentionally hides password characters. You cannot enable password visibility in the standard `adduser` prompt.

you can reset it using:

```
passwd robin
```
`robin` is the name of the user  

Use then `ls /home` to check the users available

```
ls data
```

data which we need to share to other people in teh organisation


```
ls run
```
- It stores the runtime data of the processes.  

```
ls etc
```
It has lot of system config files very important it is

### How ls command is working in kernel properly important topic ###  
Even though we haven't configured the shortcut like `sbin`  
There is something called as `PATH`  

- This will tell the linux system when somebody enters the command in the terminal basically check all the folders withing the `PATH`
- If it is in one of the folders then we can direclty execute it

``` powershell
echo $PATH
```

```
which ls
```

Use this to see where it is originally in
`/usr/bin/ls` it is in the `PATH` thats why `ls` command is executed, because `/usr/bin` is the base path in `PATH`  


### Important !!! ###

Read the `README.md`content from `02-Folder-Structure`











