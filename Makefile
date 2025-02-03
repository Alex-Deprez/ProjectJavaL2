JAVAC = javac
SRC_DIR = src
CLASSES_DIR = classes

SRC_FILES = \
    src/gameUtil/biome/Biome.java \
    src/gameUtil/building/Building.java \
    src/gameUtil/player/Player.java \
    src/gameUtil/resource/Resource.java \
    src/gameUtil/resource/TradeType.java \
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
	javadoc -sourcepath src -subpackages gameUtil.biome gameUtil.player gameUtil.resource map util -d docs
