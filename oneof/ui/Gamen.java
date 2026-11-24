package oneof.ui;

public class Gamen {
    void main(){
        BorderPane root = new BorderPane();
        
        VBox battlefield = new VBox(20);
        
        HBox enemies = new HBox(15);
        HBox allies = new HBox(15);
        HBox commands = new HBox(10);

        // 敵陣と味方陣を配置
        battlefield.getChildren().addAll(
            enemies,
            allies
        );

// コマンドを画面下部へ
        root.setCenter(battlefield);
        root.setBottom(commands);
    }
}
