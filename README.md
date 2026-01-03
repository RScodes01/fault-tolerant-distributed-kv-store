FAULT-TOLERANT DISTRIBUTED KEY-VALUE STORE
PROJECT OVERVIEW

This project implements a fault-tolerant distributed key-value store using a leader–follower architecture.
The system is designed to handle node failures gracefully, maintain strong consistency for write operations, and continue functioning automatically through leader election and recovery mechanisms.

The project progressively demonstrates core distributed systems concepts such as replication, heartbeat-based failure detection, leader election, and recovery, similar to real-world systems like Raft and ZooKeeper.

OBJECTIVES

Design a distributed key-value storage system

Ensure strong consistency for write operations

Detect node failures using heartbeats

Automatically elect a new leader on leader failure

Support node recovery without restarting the system

Observe system behavior under different failure scenarios

SYSTEM ARCHITECTURE

Architecture Model:

Leader–Follower replication

Single leader handles all client requests

Followers replicate data and monitor leader health

Clients communicate only with the leader

Logical Flow:
Client → Leader → Followers
Leader ↔ Followers (Heartbeats)

COMPONENTS

Client:

Sends PUT(key, value) and GET(key) requests

Communicates with the leader using TCP sockets

Displays server responses and latency

Leader Node:

Accepts all client requests

Maintains the authoritative key-value store

Replicates write operations to followers

Sends periodic heartbeats

Initiates leader election on failures

Follower Nodes:

Store replicated data

Respond to heartbeat messages

Participate in leader election

Can dynamically transition to leader role

TECHNOLOGY STACK

Language : Java
Networking : TCP Sockets
Concurrency : Java Threads
Storage : In-memory HashMap
Failure Detection: Heartbeat mechanism
Consistency : Leader-based replication

DATA MODEL

Each key stores:

Value (String)

Version (Logical timestamp)

Last updated time

This structure supports future extensions such as conflict resolution and snapshot-based recovery.

CONSISTENCY MODEL

Write Consistency:

Strong consistency

Writes are acknowledged only after majority replication

Read Consistency:

Reads are served from the leader

Ensures clients always observe the latest committed value

FAILURE SCENARIOS HANDLED

Follower crash:

Leader continues operation with remaining followers

Leader crash:

Followers detect failure and automatically elect a new leader

Node restart:

Node rejoins the cluster via heartbeat recovery

Temporary network delays:

Stabilized using timeout thresholds and failure-detection logic

PHASE-WISE IMPLEMENTATION

Phase 1: Single Leader Key-Value Store

TCP-based client–server architecture

Concurrent client handling using threads

In-memory data storage

Latency measurement for requests

Phase 2: Replication

Leader–Follower replication model

Synchronous replication of writes

Majority acknowledgment for consistency

Phase 3: Failure Detection

Heartbeat mechanism (PING / PONG)

Timeout-based failure detection

Recovery detection for restarted nodes

Failure stabilization to prevent flapping

Phase 4: Leader Election & Recovery

Automatic detection of leader failure

Deterministic leader election (highest node ID)

Role transition from follower to leader

Cluster continues operation without restart

LEADER ELECTION ALGORITHM

Election Rule:
The node with the highest active node ID (port number) is elected as the new leader.

Rationale:

Deterministic and simple

Prevents split-brain scenarios

Easy to reason about and debug

Suitable for academic and prototype systems

SAMPLE OUTPUT (PROOF OF CORRECTNESS)

[FOLLOWER] New leader elected: 6002
[FOLLOWER] I am the new LEADER

This output confirms:

Leader failure detection

Successful leader election

Correct role transition

PERFORMANCE METRICS

The system measures:

Read latency (milliseconds)

Write latency (milliseconds)

System availability under node failures

Recovery time after node crashes

Metrics are logged during execution and compared across different failure scenarios.

PROJECT STRUCTURE

distributed-kv-store/
|
|-- client/
| |-- KVClient.java
|
|-- leader/
| |-- LeaderServer.java
| |-- ClientHandler.java
| |-- ReplicationManager.java
| |-- FailureDetector.java
| |-- ElectionManager.java
|
|-- follower/
| |-- FollowerServer.java
| |-- FollowerHandler.java
| |-- NodeState.java
|
|-- README.txt

DESIGN TRADE-OFFS

Replication strategy : Leader-based
Election algorithm : Deterministic
Storage : In-memory
Persistence : Not implemented
Scalability : Suitable for small to medium clusters

LEARNING OUTCOMES

This project provided practical experience with:

Distributed systems architecture

TCP networking

Failure detection mechanisms

Leader election protocols

Fault tolerance and recovery

Performance analysis in distributed systems

PROJECT STATUS

Fully functional

Fault-tolerant

Leader election implemented

Recovery supported

Ready for academic evaluation