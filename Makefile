JAVAC = javac
SRC_DIR = src
CLASSES_DIR = classes
JUNIT = junit-console.jar

SRC_FILES = \
	src/gameUtil/biome/*.java \
	src/gameUtil/building/*.java \
	src/gameUtil/cost/*.java \
	src/gameUtil/item/*.java \
	src/gameUtil/player/*.java \
	src/map/*.java \
	src/util/*.java

TEST_FILES = \
	test/gameUtil/biome/*.java \
	test/gameUtil/building/*.java \
	test/gameUtil/cost/*.java \
	test/gameUtil/item/*.java \
	test/map/*.java \
	test/util/*.java

#CLASS_FILES = $(patsubst $(SRC_DIR)/%.java, $(CLASSES_DIR)/%.class, $(SRC_FILES))

all: main

main: $(SRC_FILES)
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/gameUtil/building/Livrable2.java -d $(CLASSES_DIR)
	

clean:
	rm -rf $(CLASSES_DIR)

jar:
	make clean
	make
	jar cvfe livrable2.jar gameUtil.building.Livrable2 -C $(CLASSES_DIR) .

doc:
	javadoc -quiet -sourcepath $(SRC_FILES) -subpackages gameUtil.cost gameUtil.biome gameUtil.building gameUtil.item gameUtil.player map util -d docs


try:
	java -classpath $(CLASSES_DIR) gameUtil.building.Livrable2 15 15

test: $(TEST_FILES)
	make clean
	make
	$(JAVAC) -sourcepath $(SRC_DIR) $(SRC_DIR)/gameUtil/item/*.java -d $(CLASSES_DIR)
	javac -classpath $(JUNIT):$(CLASSES_DIR) $(TEST_FILES)
	java -jar $(JUNIT) -classpath test:classes -scan-classpath
