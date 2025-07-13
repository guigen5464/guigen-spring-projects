package work.guigen.projects.java.recognizer.mybatis;

import lombok.Getter;
import lombok.Setter;

public class WebClassRecognizer {
    @Getter
    @Setter
    private DaoRecognizer daoRecognizer = new DaoRecognizer();
    @Getter
    @Setter
    private ServiceRecognizer serviceRecognizer = new ServiceRecognizer();
    @Getter
    @Setter
    private ServiceImplRecognizer serviceImplRecognizer = new ServiceImplRecognizer();
    @Getter
    @Setter
    private ControllerRecognizer controllerRecognizer = new ControllerRecognizer();

    public void createWebFiles(Class<?> clazz, String module, String codeRoot) {
        daoRecognizer.createFile(clazz, module, codeRoot);
        serviceRecognizer.createFile(clazz, module, codeRoot);
        serviceImplRecognizer.createFile(clazz, module, codeRoot);
        controllerRecognizer.createFile(clazz, module, codeRoot);
    }

}
