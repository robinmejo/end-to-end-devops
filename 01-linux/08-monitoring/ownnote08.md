## Monitoring

```
top
```

It will show live data or monitoring


press `CTRL+C` to come out
```
htop
```

it will give same data with more good data, its like a wrapper of top

`vmstat` --> to check cache , free memory and all

`free -m` --> Will show free data

`free -h` --> in human readable format

`nproc` --> Amount of CPU available on this machine

`df -h` --> available and used disk space of file systems.

`du -sh` --> is used to check the total disk space occupied by the current directory.

|Part|	Meaning|
|---|---|
|`df` | Disk Free|
|`du`|	Disk Usage|
|`-s`	|Summary (show total usage only)|
|`-h`|	Human-readable format (KB, MB, GB)

#### Real-world example  
Suppose your Linux EC2 server is running at 95% CPU usage.


- Prometheus collects CPU usage metrics.
- Grafana displays CPU usage in a graph.
- CloudWatch can trigger an alarm if CPU usage crosses a configured threshold.
- The DevOps engineer investigates and fixes the issue.  
#### In simple terms:  

- Linux commands (df -h, free -h, top) → Check manually.
- `Prometheus` → Collect metrics.
- `Grafana` → Visualize metrics.
- `CloudWatch` → Monitor AWS resources, logs and alerts.


![alt text](monitoring.png)

#### Remember: 
 Node Exporter → Collects | Prometheus → Stores | Grafana → Visualizes | Slack → Notifies. 🚀

 