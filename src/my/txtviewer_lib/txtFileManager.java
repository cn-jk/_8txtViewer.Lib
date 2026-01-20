/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package my.txtviewer;
package my.txtviewer_lib;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
//import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.Consumer;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

/**
 *
 * @author user4
 */
public class txtFileManager implements my.txtviewer_lib.I1Model {
    
    private Collection<Charset> $iso8859_5= Charset.availableCharsets().values(); //.toString();
/**
 [Big5, Big5-HKSCS, CESU-8, EUC-JP, EUC-KR, GB18030, GB2312, GBK, IBM-Thai, IBM00858, IBM01140, IBM01141, IBM01142, IBM01143, IBM01144, IBM01145, IBM01146, IBM01147, IBM01148, IBM01149, IBM037, IBM1026, IBM1047, IBM273, IBM277, IBM278, IBM280, IBM284, IBM285, IBM290, IBM297, IBM420, IBM424, IBM437, IBM500, IBM775, IBM850, IBM852, IBM855, IBM857, IBM860, IBM861, IBM862, IBM863, IBM864, IBM865, IBM866, IBM868, IBM869, IBM870, IBM871, IBM918, * ISO-2022-CN, ISO-2022-JP, ISO-2022-JP-2, ISO-2022-KR, ISO-8859-1, ISO-8859-13, ISO-8859-15, ISO-8859-16, ISO-8859-2, ISO-8859-3, ISO-8859-4,
 * ISO-8859-5, ISO-8859-6, ISO-8859-7, ISO-8859-8, ISO-8859-9, JIS_X0201, JIS_X0212-1990,
 * KOI8-R, KOI8-U, Shift_JIS, TIS-620,
 * US-ASCII,
 * UTF-16, UTF-16BE, UTF-16LE, UTF-32, UTF-32BE, UTF-32LE,
 * UTF-8, windows-1250,
 * windows-1251, windows-1252, windows-1253, windows-1254, windows-1255, windows-1256, windows-1257, windows-1258, windows-31j, x-Big5-HKSCS-2001, x-Big5-Solaris, x-euc-jp-linux, x-EUC-TW, x-eucJP-Open, x-IBM1006, x-IBM1025, x-IBM1046, x-IBM1097, x-IBM1098, x-IBM1112, x-IBM1122, x-IBM1123, x-IBM1124, x-IBM1129, x-IBM1166, x-IBM1364, x-IBM1381, x-IBM1383, x-IBM29626C, x-IBM300, x-IBM33722, x-IBM737, x-IBM833, x-IBM834, x-IBM856, x-IBM874, x-IBM875, x-IBM921, x-IBM922, x-IBM930, x-IBM933, x-IBM935, x-IBM937, x-IBM939, x-IBM942, x-IBM942C, x-IBM943, x-IBM943C, x-IBM948, x-IBM949, x-IBM949C, x-IBM950, x-IBM964, x-IBM970, x-ISCII91, x-ISO-2022-CN-CNS, x-ISO-2022-CN-GB, x-iso-8859-11, x-JIS0208, x-JISAutoDetect, x-Johab, x-MacArabic, x-MacCentralEurope, x-MacCroatian, x-MacCyrillic, x-MacDingbat, x-MacGreek, x-MacHebrew, x-MacIceland, x-MacRoman, x-MacRomania, x-MacSymbol, x-MacThai, x-MacTurkish, x-MacUkraine, x-MS932_0213, x-MS950-HKSCS, x-MS950-HKSCS-XP, x-mswin-936, x-PCK, x-SJIS_0213, x-UTF-16LE-BOM, X-UTF-32BE-BOM, X-UTF-32LE-BOM, x-windows-50220, x-windows-50221, x-windows-874, x-windows-949, x-windows-950, x-windows-iso2022jp]
 *
 */
    private String  $charsetName = "ISO-8859-5"; // "KOI8-R" "KOI8-U"
    private Charset $defaultCharset = Charset.forName($charsetName);
    
    private String filePath;
    private Path   path;
    private int    TotalNumber_Lines_in_file = 0;
    
        /**
         * 2024-06-04
         * File presented in txtViewer
         */
    private final int MINIMAL_number_a_lines_in_section = 200;
    private final int MAXIMUM_number_a_sections_for_presented_file_in_txtViewer = 5;
    private       int REALY_number_a_lines_in_section = 200;
    private       int REALY_number_a_sections_for_presented_file_in_txtViewer = 5;
    
    private Record nom_line;
    private Map<Integer, String> $content = new TreeMap<>();
    private List<Record>         $content4= new ArrayList<>();
    private Record[]             $content8= new Record[7]; // = Map<Integer, String> $content = new TreeMap<>();
    
    private void SetFile(String filePath) {
            this.filePath = filePath;
            this.path = Paths.get(filePath);

            Stream StreamLines = null;            

            try {
                StreamLines = Files.lines(this.path);
            } catch (IOException ex) {
                Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                this.TotalNumber_Lines_in_file =
                (StreamLines == null)  ?  0  :  (int)StreamLines.count();                    
            }
    }
    
    private void PaginationFile() {
            /**
             * 2.)
             * 2024-06-04
             * Важлцва секция !!
             * Цьому так подвийни лапкы {{ .. }}
             */
            var v0 = 0;
            var v2 = this.TotalNumber_Lines_in_file;
            var $1000 = ((this.MINIMAL_number_a_lines_in_section * this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer));

            if (this.TotalNumber_Lines_in_file <= $1000) {

                this.REALY_number_a_lines_in_section = this.MINIMAL_number_a_lines_in_section;

                do {
                        v0 += 1;
                        v2 -= this.MINIMAL_number_a_lines_in_section;
                } while (v2 > 0);

                this.REALY_number_a_sections_for_presented_file_in_txtViewer = v0; //this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer;
            }            
            
            if (this.TotalNumber_Lines_in_file  > $1000) {

                v0 =   this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer;
                v2 =   this.TotalNumber_Lines_in_file;

                this.REALY_number_a_sections_for_presented_file_in_txtViewer=
                            this.MAXIMUM_number_a_sections_for_presented_file_in_txtViewer;
                
                this.REALY_number_a_lines_in_section = ((v2 / v0));
            }
    }
    
    private byte[] GetBytes(String filePath) {        
        /**
        // variant 1
        //
        //        byte[] $array = new byte[(int)(new File(filePath)).length()];
        //        File $file = new File(filePath); 
        //        try (FileInputStream $stream = new FileInputStream($file)) {
        //            $stream.read($array);
        //        }
        */
        
        /**
        // variant 2
        */
        Path $path = Paths.get(filePath);
        byte[] $array = {};
        try {
            $array = Files.readAllBytes($path);
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }        
        return $array;
    }

    @Override
    public boolean IsExist(String filePath) {
        /**
         * 1).
         * 2024-06-04
         * Tested is file?
         */
        boolean isExist = (new File(filePath)).exists();

        if (isExist == true) {{ SetFile(filePath); PaginationFile(); }}

        return isExist;
    }

    @Override
    public String GetContent(String filePath) {
        
        Path $path = Paths.get(filePath);
        String $content = "";
        try {
            $content = Files.readString($path);
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $content;
    }
    /**
     * 2024-05-10
     * 
     * public abstract String GetContent(   String filePath, byte get_Hex_Content_to_string_from_array_bytes); // Yes
     * @param filePath
     * @param b
     * @return 
     */
    @Override
    public String GetContent(String filePath, byte b) {
        
        byte[] array = this.GetBytes(filePath);
        
        StringBuilder $Builder = new StringBuilder();
        
        var $delimiter = " ";
        String $Hex; // = "";
        var k = 1;
        
        for (byte $b : array) {

                $Hex = this.MakeString($b);
                $Hex = String.format("%s%s", $Hex, $delimiter);
                $Builder.append($Hex);
                
                $delimiter = " ";  // 2024-05-10  --->  " "    " | "    "/n"
                
                k += 1;
                
                if (k ==16) { $delimiter = "\n";   k = 0;} // i = 0;}
                if (k == 8) { $delimiter = " | ";}         // i = 0;}               
                
        }
        return $Builder.toString().toUpperCase();
    }
    
    private String MakeString  (byte b) {
        
                var $str = "0000";
                var $str2= String.format("%s%s", $str, Integer.toHexString((int)b));
                
                var $Hex = (new StringBuilder($str2)).reverse().substring(0, 2); 
                var $Hex2= new StringBuilder($Hex);
                
                return $Hex2.reverse().toString();
    }

    @Override
    public String GetContent(String filePath, Charset encoding, String[] list) {
//  public String GetContent(String filePath, Charset encoding, long from, long to) {
//  public String GetContent(String filePath, Charset encoding, List<String> list) {

        final Path $path = Paths.get(filePath);
        StringBuilder $content = new StringBuilder("");
        
//        final
                List<String> $List = new ArrayList<>();
        //final List<Nom_Line_record> $Content_list = new ArrayList<>();
        
        final long $From   = 15; // final long $To = 50;
        final int $Limit_for_read= 50; // limit; ($To - $From);
        Stream<String> $StreamLines; // = Files.lines($path, encoding);            
        
        try {
//            $size = Files.size($path);
//            $size = ($size < 1024) ? 1024 : $size/2;
            
            $StreamLines = Files.lines($path, encoding);            
            int $NumberOfLines = (int)$StreamLines.count();
            
            $StreamLines = Files.lines($path, encoding);            
//            $StreamLines.skip($From).limit($Limit_for_read).forEach(l -> $content.append(l + "\n"));
//            $StreamLines.skip($From).limit($Limit_for_read).forEach(l -> $List.add(l));
            $List = $StreamLines.skip($From).limit($Limit_for_read).toList();
            
            for (int i = 0; i < $Limit_for_read; i++) {
                $content.append(($From+ i+ 1) + "|\t" + $List.get(i) + "\n");
            }
            
//            String[] $mainArray = new String[$Limit_for_read];
            
//            Arrays.fill($mainArray, "");
            
//            long $sizeList = ($NumberOfLines  < 1024) ? $NumberOfLines  : 1024; // : $linesTotal/2;
            
//            for (int i = $From; i < $To; i++) {
//                $mainArray[i] = "";
//            }
         
            
//            $content= Files.readString($path, encoding);
            
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $content.toString();
    }
        
    @Override
    public String GetContent(String filePath, Charset encoding) {

        Path $path = Paths.get(filePath);

        String $content = "";
        try {
            $content= Files.readString($path, encoding);
        } catch (IOException ex) {
            Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        }
        return $content;
    }

    @Override
    public String GetFileInfo(String filePath) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String FindMeString(String filePath, String findMe, String charsetName) {
        
            String result = "";
            final String CURRENT_CHARSET = charsetName; // 2024-05-24 -- Це encding(charset) поля(_view.j05TF_String_for_search) из формы
        
          try {
              //Charset $encoding = Charset.forName(charSet);
              byte[] byteArray_for_search  = findMe.getBytes(CURRENT_CHARSET);

              // FindMeString if you can !
              result = finder(filePath, byteArray_for_search, charsetName);

          } catch (UnsupportedEncodingException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
          } catch (IOException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
          }
            return result;
    }
    
    private String finder(String filePath, byte[] byteArray_for_search, String charSetName) {
        
        StringBuilder result = new StringBuilder("Поиск строки: "+Arrays.toString(byteArray_for_search) +".\n Результат поиска:\n");
        
        try (Scanner sc = new Scanner(Paths.get(filePath), charSetName)) {            
            
            String scannerLine; // = sc.nextLine().getBytes($charsetName);
            byte[] line; // = sc.nextLine().getBytes($charsetName);
            int counterMismatch = 0;
            int counterLine = 0;

            while (sc.hasNextLine()) {
                scannerLine = sc.nextLine();
                line = scannerLine.getBytes(charSetName);
                counterLine += 1;

                String sLine = Arrays.toString(line).replace(", ", " ");
                       sLine = sLine.replace("[", " ");
                       sLine = sLine.replace("]", " ");
                       
                String sFor_search = Arrays.toString(byteArray_for_search).replace(", ", " ");
                       sFor_search = sFor_search.replace("[", " ");
                       sFor_search = sFor_search.replace("]", " ");
                       
                var gh = sLine.contains(sFor_search);

                if (gh == true) {
                    result.append(String.format("\n%3d-%3d-%s", ++counterMismatch, counterLine, scannerLine));
                }
            }
            
        } catch (FileNotFoundException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        } catch (UnsupportedEncodingException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
              Logger.getLogger(txtFileManager.class.getName()).log(Level.SEVERE, null, ex);
          }
        
        return result.toString();
    }
}

              //if (k == 8) { $delimiter = "\n";   k = 0;} // i = 0;}
              //if (k == 4) { $delimiter = " | ";}         // i = 0;}
              

//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

            //final String CHARSET_UTF8 = "UTF-8"; // 2024-05-24 -- Це encding(charset) поля(_view.j05TF_String_for_search) из формы
            //final String CHARSET_UTF16= "UTF-16"; // 2024-05-24 -- Це encding(charset) поля(_view.j05TF_String_for_search) из формы

              //byte[] byteArray_for_search8 = findMe.getBytes(CHARSET_UTF8);
              //byte[] byteArray_for_search16= findMe.getBytes(CHARSET_UTF16);


//        int $avail = Charset.availableCharsets().size();
//        var $charset = Charset.defaultCharset();
//        var $koi8 = Charset.defaultCharset();
//        var $iso8859_5= Charset.availableCharsets().values().toString();
//        var $win1251= Charset.defaultCharset();

//        try (Scanner sc = new Scanner(new File(filePath), charSetName)) {
//        }
//        try (Scanner sc = new Scanner(new FileReader(filePath))) {
//        }

//
//    private String GetDBFHead  (String filePath) {  
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }

//    private String GetDBFList  (String filePath) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }

//    @Override
//    public String GetFieldsList(String filePath) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }    

//    /**
//     * 2024-05-10
//     * 
//     * public String GetContent(String filePath, short get_Table_Content_to_string_from_dbf_file_by_ArrayList)
//     * @param filePath
//     * @param s
//     * @return 
//     */
//    @Override
//    public String GetContent(String filePath, short s) {
//        
//        byte[] array = this.GetBytes(filePath);
//        
//        StringBuilder $Builder = new StringBuilder();
//        
//        var $delimiter = " ";
//        String $Hex; // = "";
//        var k = 1;
//        
//        for (byte $b : array) {
//
//                $Hex = this.MakeString($b);
//                $Hex = String.format("%s%s", $Hex, $delimiter);
//                $Builder.append($Hex);
//                
//                $delimiter = " ";  // 2024-05-10  --->  " "    " | "    "/n"
//                
//                k += 1;
//                
//              //if (k == 8) { $delimiter = "\n";   k = 0;} // i = 0;}
//              //if (k == 4) { $delimiter = " | ";}         // i = 0;}
//              
//                if (k ==16) { $delimiter = "\n";   k = 0;} // i = 0;}
//                if (k == 8) { $delimiter = " | ";}         // i = 0;}               
//                
//        }
//        return $Builder.toString().toUpperCase();
//    }

//        int $avail = Charset.availableCharsets().size();
//        var $charset = Charset.defaultCharset();
//        var $koi8 = Charset.defaultCharset();
//        var $iso8859_5= Charset.availableCharsets().values().toString();
//        var $win1251= Charset.defaultCharset();