`Linux` automatically setups up file permission on files and folders automatically

if u want to modify according to organsiation requirement


`chmod` and `chown` u can use these commands to modify

## Can we see how linux setups the permission ?


create 2 user 

```
adduser developer
```
```
adduser qe
```
```
cat /etc/passwd
```
```
su -developer
```
```
su - qe
```

in 2 different tabs have it

`cd /tmp`--> `vim helloworld.sh` --> Add something

like below dummy data
```
#!/bin/bash

echo "hello world"
```
then go qe and it will be `readonly` format only 

`rm helloworld.sh`

it wont be allowed in `qe`

## How to modify the permission like i shouldnt read the file also ? 

``` bash
chmod o= helloworld.sh
```

if we go and do this command in `developer` it wont be visible for anyone 

u will get `cat: helloworld.sh: Permission denied` in `qe`

<img src="permissions.png" alt="permissions image" width="600">

`r` --> read
`w` --> write
`x` --> Execute the shell script

Above are the permissions

Use below commands to execute shell scripts

``` bash
./helloworld.sh
```


A `.sh` file is a Shell Script file used in Linux and Unix-based operating systems.

It contains multiple Linux commands written together, which can be executed as a script instead of typing commands one by one.

Example: `demo.sh`
``` bash
#!/bin/bash

echo "Welcome to Linux"

mkdir robin
cd robin

touch demo.txt

echo "File created successfully
```


|Syntax|	Meaning|
|---|---|
|`.sh`|	Shell script file extension|
|`#!/bin/bash`	|Specifies Bash as the interpreter|
|`echo`|	Prints text|
|`mkdir`|	Creates a directory|
|`cd`	|Changes directory|
|`touch`|	Creates an empty file|


how to change permission go to `root` and then `tmp` folder

``` bash
chmod u=rwx helloworld.sh
```


|Symbol	|Meaning|
|---|---|
|`u`	|User / Owner|
|`g`	|Group|
|`o`	|Others|
|`a`	|All (user, group, others)|
|`r`	|Read|
|`w`	|Write|
|`x`	|Execute|
|`+`	|Add permission|
|`-`	|Remove permission|
|`=`	|Set exact permission|


`Examples:`

```
chmod g=rw helloworld.sh
chmod o+r helloworld.sh
chmod a+x helloworld.sh
```
<img src="./numbering.png" alt="numbering image" width="1200">

One more command is there

`chown` --> Change the ownership of the file or folder

to change permission u need to be the `root` user or `root` permission
``` bash
chown qe:qe test.sh
```
`-rw-rw---- 1 developer developer   32 Dec 14 13:22 helloworld.sh`

developer 2 times coming naa 1st is `username` and 2nd is `groupname`

<img src="./changed.png">



