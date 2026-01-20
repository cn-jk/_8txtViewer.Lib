/**
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
//package my.txtviewer;
package my.txtviewer_lib;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

/**
 *
 * @author user4
 * 
 * 2024-05-10
 * я переименновал интерФасе IFileManager на I1Model
 */
public interface I1Model {
    
    public abstract String FindMeString(String filePath, String string_for_search, String charSet); // No
//    public abstract String  GetFind(    String filePath, byte[] string_for_search); // No
    
    public abstract String GetContent(  String filePath); // Yes
    public abstract String GetContent(  String filePath, Charset encoding);
    public abstract String GetContent(  String filePath, Charset encoding, String[] list);
    
    public abstract String GetContent(  String filePath, byte get_Hex_Content_to_string_from_array_bytes); // Yes
    public abstract String GetFileInfo( String filePath); // No
    public abstract boolean IsExist(    String filePath); // Yes
    //public abstract String GetContent(   String filePath, short get_Table_Content_to_string_from_dbf_file_by_ArrayList); // Yes
    
    /**
    2024-05-24--public abstract String GetFieldsList(String filePath); // No
    * 
    private abstract byte[] GetBytes    (String filePath); // Yes
    private abstract String GetDBFHead  (String filePath);  
    private abstract String Get???????  (String filePath);
    */ 
}
