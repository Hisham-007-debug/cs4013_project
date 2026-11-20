SRC_DIR = src
BUILD_DIR = build

.PHONY: build

build:
	javac -cp $(SRC_DIR) -d $(BUILD_DIR) $(SRC_DIR)/RecordsCLI.java
	jar cfe StudentRecords.jar RecordsCLI -C $(BUILD_DIR) .

clean:
	rm -rf $(BUILD_DIR)
	rm -f StudentRecords.jar
