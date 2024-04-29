package ar.com.algtech.domain.commons;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class DateHelper {

	public static final String FORMAT_YY = "yy";
	public static final String FORMAT_YYYY = "yyyy";
	public static final String FORMAT_MM = "MM";
	public static final String FORMAT_YYYYMM = "yyyyMM";
	public static final String FORMAT_YYYYMMDD = "yyyyMMdd";
	public static final String FORMAT_YYYYMMDDHHMMS = "yyyyMMdd HHmmss";
	public static final String FORMAT_DDMMYY = "dd/MM/yy";
	public static final String FORMAT_DDMMYYYY = "dd/MM/yyyy";
	public static final String FORMAT_DDMMYYYY_WITHOUT_GUIONES = "ddMMyyyy";
	public static final String FORMAT_DDMMYY_WITHOUT_GUIONES = "ddMMyy";
	public static final String FORMAT_DDMMYYYY_GUIONES = "dd-MM-yyyy";
	public static final String FORMAT_MMDDYYYY = "MM/dd/yyyy";
	public static final String FORMAT_DDMMYYYY_HHMM = "dd/MM/yyyy hh:mm";
	public static final String FORMAT_DDMMYYYY_HHMMSS = "dd/MM/yyyy hh:mm:ss";
	public static final String FORMAT_DDMMYYYY_HHMMSS_24HS = "dd/MM/yyyy HH:mm:ss";
	public static final String FORMAT_DDMMYYYY_HHMMSS_sss_24HS = "dd/MM/yyyy HH:mm:ss.SSS";
	public static final String FORMAT_YYYYMMDDHHMMSS = "yyyyMMddHHmmss";
	public static final String FORMAT_DDMMYYYYHHMMSS = "ddMMyyyyHHmmss";
	public static final String FORMAT_YYYYMMDDHHMM = "yyyyMMddHHmm";
	public static final String FORMAT_FOR_FILE = "ddMMyyyy-HHmmss";
	public static final String FORMAT_YYYY_MM_DD_HH_MM_AMPM = "yyyy-MM-dd HH:mm aa";
	public static final String FORMAT_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
	public static final String FORMAT_YYYY_MM_DD_HH_MM = "yyyy-MM-dd HH:mm";
	public static final String FORMAT_YYYY_MM_DD = "yyyy-MM-dd";
	public static final String FORMAT_DD_MM_YYYY_HH_MM = "dd-MM-yyyy HH:mm";
	public static final String FORMAT_DD_MM_YYYY_HH_MM_SS = "dd-MM-yyyy HH:mm:ss";
	public static final String FORMAT_HH_MM = "HH:mm";
	public static final String FORMAT_HH_MM_2 = "HH,mm";
	public static final String FORMAT_HH_MM_WITHOUT_POINT = "HHmm";
	public static final String FORMAT_HH_MM_SS_SEP = "HH:mm:ss";
	public static final String FORMAT_HH_MM_SS = "HHmmss";
	
	public static final String FORMAT_EN_LETRAS = "LETRAS";
	
	/**
	 * Convierte un objeto Date a un String con el siguiente formato: dd/MM/yyyy
	 * yyyy-MM-dd
	 * @param date
	 * @param formato
	 * @return String con fecha Formateada
	 */
	public static String dateToString(Date date, String formato)
	{
		if (formato.equals(FORMAT_EN_LETRAS)) {
			String[] MESES = {"Enero ", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
			Calendar calendar = GregorianCalendar.getInstance();
			calendar.setTime(date);
			return String.format("%d de %s de %s", calendar.get(Calendar.DAY_OF_MONTH), MESES[calendar.get(Calendar.MONTH)], calendar.get(Calendar.YEAR));
		}
		
		SimpleDateFormat sdf = new SimpleDateFormat(formato);
		if (date != null) {
			return sdf.format(date);
		}
		return "";
	}
	
	public static Date stringToDate(String strDate, String formato)
	{
		ParsePosition posicion;
		SimpleDateFormat formateador;
		Date fecha = null;

		if (null != strDate && strDate.trim().length() > 0) {
			posicion = new ParsePosition(0);
			formateador = new SimpleDateFormat(formato);
			fecha = formateador.parse(strDate, posicion);
		}

		return fecha;
	}
	
	public static void main(String[] args) {
		String fecha = "20141101";
		String hora = "160521";
		
		
		Date fechaDate = DateHelper.stringToDate(fecha+hora.replace(":", ""), DateHelper.FORMAT_YYYYMMDDHHMMSS); 
		
		System.out.println(fechaDate);
	}
}
