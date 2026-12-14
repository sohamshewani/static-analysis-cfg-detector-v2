all: build

build: 
	gradle build

run-tests: 
	gradle test

.PHONY: all build run-tests