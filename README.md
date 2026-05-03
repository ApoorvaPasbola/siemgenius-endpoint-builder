# endpoint-builder
SiemGenius Downstream service endpoint builder.
Whole project is built on Apache Camel as the core library

## Description
The idea behind this module was to separate the publisher logic of the project from the core-service module ( which 
generates the messages ). And make it open source so that more developers can add or update the endpoints

## Installation
Run `mvn install`

## Usage
This project consumes data from the core-service module and then publishes to the down stream services 

## Contributing
This whole project is open sourced and accepts the support from other teams or developers. To add more features to the 
project please raise a PR and assign it to one of the developers from [Code Gladiators]()

## Authors and acknowledgment
Thanks to all the Team members of [Code Gladiators]() for all the good work done in the project.
