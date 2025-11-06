package in.nareshit.ankit.view;

import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsView;
import in.nareshit.ankit.entity.Specialization;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SpecializationExcelView extends AbstractXlsView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		response.addHeader("content-Disposition", "attachment;filename=SPECS.xls");

		List<Specialization> list = (List<Specialization>) model.get("list");

		Sheet sheet =  workbook.createSheet("SPECIALIZATION");
		setHead(sheet);
		setBody(sheet,list);
		
		
		

	}

	private void setHead(Sheet sheet) {
		Row row=sheet.createRow(0);
		row.createCell(0).setCellValue("ID");
		row.createCell(1).setCellValue("CODE");
		row.createCell(2).setCellValue("NAME");
		row.createCell(3).setCellValue("NOTE");
		
	}
 private void	setBody( Sheet sheet,List<Specialization> list) {
	 int rowNum=0;
	   for(Specialization spec:list) {

			 Row row=sheet.createRow(rowNum++);
			   row.createCell(0).setCellValue(spec.getId());
			   row.createCell(1).setCellValue(spec.getSpecCode());
			   row.createCell(2).setCellValue(spec.getSpecName());
			   row.createCell(3).setCellValue(spec.getSpecNote());
			 
	   }
	 
	 
	 
	 
 }

}
