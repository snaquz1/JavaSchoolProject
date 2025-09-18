import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DLG extends JDialog{
    private JButton BWord;
    private JPanel contentPane;
    private JButton BPwrPnt;
    private JButton BExcel;
    
    public DLG() {
        setContentPane(contentPane);
        setModal(true);
        Runtime rt = Runtime.getRuntime();
        BWord.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    rt.exec("\"C:\\Program Files\\Microsoft Office\\root\\Office16\\WINWORD.EXE\"");
                }catch (Exception exc){
                    
                };
            }
        });
        BExcel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    rt.exec("\"C:\\Program Files\\Microsoft Office\\root\\Office16\\EXCEL.EXE\"");
                }catch (Exception exc){

                };
            }
        });
        BPwrPnt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    rt.exec("\"C:\\Program Files\\Microsoft Office\\root\\Office16\\POWERPNT.EXE\"");
                }catch (Exception exc){

                };
            }
        });
    }
}
