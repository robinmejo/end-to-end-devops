### User Management ###  
In `personal laptop` we dont use much User as we are the admin 


When we talk about `linux server` - 90% people will use this only

consider if everyone in company have root access or admin access and one person deleted `sbin`
if we dont know who have deleted it is called as  `lack of accountability`

in order to avoid that we will cteate `users` and `groups`

based on that we will `grant` permissions

So we are going to do following things 

1. how to create user
2. how to setup password
3. how to login as an individual user instead of root user
4. groups

``` bash
useradd robinmejo
```
it wont add a `home directory`

``` bash
vim /etc/passwd
```
after this to close it type `:qa`

if it shows `bash: vim: command not found` then follow below command 

``` bash
apt install vim
```

or u can use 

``` bash
cat /etc/passwd
```
to update `password` use the below one
``` bash 
passwd robin
```
here `robin` is the user we have created

We can use below to see `password` but in encrypted way
```bash
cat /etc/shadow
```

### important question ###

Can we decrypt this password if we have access to a `linux server` ?

Answer is `no` , although we have encryperd password , we have `SHA256` encryption type we are using , so decryption is not possible as it is a one way encryption  

he said some tools are there which helps to decrypt it for basic passwords , but it is not allowed in the organisation

how to `delete` user from the organisation

``` bash
userdel robin
```

if we see `ls /home/` their is not folder called as `robin` or `shree`

if we want to add `more details` and `home directory` for the user we need to use `adduser robin`

``` bash
userdel -r shree
```
if u want to delete home directory also means

- `userdel shree` → Deletes user account.
- `userdel -r shree`→ Deletes user account + home directory.
- `rm -r /home/shree` → Deletes an already-orphaned home directory.


| Part |Meaning |
|---|---|
|`ls`	|List files and directories|
|`-l`|	Long listing format (permissions, owner, size, date)|
|`-d`|	Display the directory itself, not its contents|
|`/home/shree`|	Directory path|


To switch to `user` or `robin` from `root`
``` bash
su - robin
```
we can check using another command called as `whoami`

`su` means `switch user`

we can try below command to remove `sbin` as it is the system binaries only admin can delete it 

be `cautious` before doing this

``` bash
rm -rf /sbin
```

that is the power of `User Management`

type `logout` or `CTRL+D` to come out of the user to the root folder


`useradd` is very powerful when we are writing `scripts` like in shellscripts to create user and proceed accordingly 

``` bash
groupadd devops
```
For adding the groups 

For checking it 
```bash 
cat /etc/group
```
How to add one user in the group
``` bash
usermod -aG devops robin
```
if it is `password` protected switch to user robin using `su - robin` and then use the command `usermod -aG devops robin` 

`Solution:`  Use sudo command if above is not working  

`sudo usermod -aG devops shree`  

Remember:
- Normal user (`$`) → May need sudo.
- Root user (`#`) → Execute commands directly.

When you execute: `adduser shree`

Ubuntu tries to:
1. Create a user named shree.
2. Create a primary group named shree.
3. Create a home directory /home/shree.

## For Group Commands

| Command | Purpose |
|---|---|
| `id shree` | Check whether user exists |
| `getent group shree` | Check whether group exists |
| `groupdel shree` | Delete an existing group |
| `groupadd shree` | Create a new group |
| `adduser shree` | Create a new user |
| `getent passwd shree` | Check user account details |
| `getent group` | List available groups |

## User Creation Commands

| Command | Meaning |
|---|---|
| `adduser shree` | Creates user interactively |
| `useradd shree` | Creates user |
| `useradd -m shree` | Creates user with home directory |
| `useradd -s /bin/bash shree` | Specifies Bash as login shell |
| `useradd -m -s /bin/bash shree` | Creates user with home directory and Bash shell |
| `passwd shree` | Sets or changes user password |



`getent` stands for Get Entries.

| Command | Meaning |
|---|---|
| `getent` | Get entries from system databases |
| `getent passwd` | Display all user entries |
| `getent passwd shree` | Display details of shree |
| `getent group` | Display all group entries |
| `getent group devops` | Display details of devops |



|Part|Meaning|
|---|---|
|usermod|	Modify an existing user|
|-a|	Append (add without removing existing groups)|
|-G	|Specify supplementary groups|
|devops|	Group name|
|shree	|Username|


## How does this entire thing work in real time ?

When i join company i won't be asked to join a `linux container environment`  
like we did in docker desktop

ill be asked to login into a `real linux server`

On cloud platform like `AWS` or `Azure` , comapanies have something called as `virtual machine`

its like a Machine is on the physical linux server

So we will log into the `VM(Virtual Machine)` or `instances` like below 

<img src="./instances.png" alt="instances" width="500">  

<img src="./instance_details.png" alt="instance_details" width="500">

`Manager` or `Devops Engineer` or `server admin` will provide the 

- ipaddress from above image
- username 
- password

Then we need to log into the `linux server` and work like we did in container


Now to connect to this linux environment we need something called `SSHClient` 


<img src="./sshclient.png" alt="sshclient" width="500">


here `ssh client` example is `Gitbash` in our windows machine 


#### How to connect ?

Synthax
``` bash
ssh username@public_ip_address_of_instance
```
``` bash
ssh robin@3.82.240.52
```

it will ask for password, use it as shared by admin

``` bash
whoami
```

To check the username is correct or not 

``` bash
uname -a
```

It will provide Details of linux instance, that is `private IPv4 Address` from the First image above

#### To see password authentication is enabled or not 

We can see in AWS only

```
cat /etc/ssh/sshd_config.d/60-cloudimg-settings.conf
```
if it is `no` make it yes and do the below command

after doing above go to user
``` bash
sudo systemcl restart ch
```
