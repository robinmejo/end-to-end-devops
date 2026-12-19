Disk management is also a common task of admins 
Admin where add storgae and remove storage 

Linux --> Storage(8Gb) --> initially it wil be good , each applicatiuon every minute add the logs, info logs debug logs , audit logs 

Eventually it will become huge size

Companies do is liek they zip or achive and compress it in same instance 

Evn after six month we will run out of storage 

ins such cases we need to have backup or delete or increase storage


### How to Add volume to existing instance ?

By default the volume That we create is `Block` storage but our applications cannnot directly use `Block` storage

So we need to convert to `ext4` or `XFS`

![alt text](<AWS EC2 Volume Attachment Cheat Sheet.png>)

![alt text](<Linux EBS Volume Setup Guide.png>)

### Practical steps:

First connect to instance

```
lsblk
```
list that the blogs that are attached to the instance

![](image.png)

We can ignore theses, which are used by EC2 instance for snapshots

Focus should be on these below 

![alt text](image-1.png)

Here disk is partitioned into 4 parts

7Gb is on the root

verify using 
```
df -h
```
To get more info about Partitions use this command 

```
fdisk -l
```
instead of `lsblk`

# Disk Partitions in Linux / Operating Systems

A **partition** is a section of a physical hard disk or SSD that is separated to store data independently.

## 1. Windows Partitions

Example:
- `C:` – Windows OS
- `D:` – Personal files
- `E:` – Backup files

## 2. Linux Partitions

Linux commonly uses the following partitions:

- `/` – Root partition (OS files)
- `/home` – User files
- `/boot` – Boot files
- `swap` – Virtual memory

**In simple words:** A partition is a logical division of a physical storage device.

![alt text](image-2.png)

while creating volume always see availability zone is same as instance

https://054814717769-qhj2arlq.ap-southeast-2.console.aws.amazon.com/ec2/home?region=ap-southeast-2&utm_source=chatgpt.com#InstanceDetails:instanceId=i-0232db7508f59deee

use this above link for seeing instance and all other details


`umount` is opposite of `mount`




