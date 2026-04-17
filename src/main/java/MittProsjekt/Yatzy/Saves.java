package MittProsjekt.Yatzy;

import java.io.FileNotFoundException;
import java.io.File;

public interface Saves {
    
    public void save(String filename, YatzyGame game) throws FileNotFoundException;

    public File getFile(String filename); 
}
