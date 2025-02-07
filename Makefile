JAVAC = javac
SRC_DIR = src
CLASSES_DIR = classes

SRC_FILES = \
	src/gameUtil/biome/*.java \
	src/gameUtil/building/*.java \
	src/gameUtil/player/Player.java \
	src/gameUtil/item/*.java \
	src/map/CreateMap.java \
	src/map/CreateMapMain.java \
	src/util/Board.java \
	src/util/Cell.java \
	src/util/ConsoleColor.java \
	src/util/Direction.java \
	src/util/InvalidPositionException.java \
	src/util/Position.java

CLASS_FILES = $(patsubst $(SRC_DIR)/%.java, $(CLASSES_DIR)/%.class, $(SRC_FILES))

all: $(CLASS_FILES)

$(CLASSES_DIR)/%.class: $(SRC_DIR)/%.java
	@mkdir -p $(dir $@)
	$(JAVAC) -d $(CLASSES_DIR) $<

clean:
	rm -rf $(CLASSES_DIR)

jar:
	make
	jar cvfe livrable1.jar map.CreateMapMain -C classes .

doc:
	javadoc -sourcepath src -subpackages gameUtil.biome gameUtil.player gameUtil.item map util -d docs

test:
	javac -classpath junit-console.jar:classes test/map/*.java
	javac -classpath junit-console.jar:classes test/gameUtil/item/*.java
	javac -classpath junit-console.jar:classes test/gameUtil/biome/*.java
	javac -classpath junit-console.jar:classes test/gameUtil/building/*.java
	javac -classpath junit-console.jar:classes test/util/*.java
	java -jar junit-console.jar -classpath test:classes -scan-classpath
