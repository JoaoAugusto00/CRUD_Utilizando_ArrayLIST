

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Servlet2
 */
@WebServlet("/Servlet2")
public class Servlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Servlet2() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
			
		
		
		
		PrintWriter pw = response.getWriter();
		
		
		
		
		//LISTAR
		if (Servlet.lista_Pacientes.size() > 0) {
			
			for (int i = 0; i < Servlet.lista_Pacientes.size(); i++) {

				

				pw.println("<br><br>NOME Paciente :"+Servlet.lista_Pacientes.get(i).getNome());
				pw.println("<br><br>Altura Paciente :"+Servlet.lista_Pacientes.get(i).getAltura());
				pw.println("<br><br>Sexo Paciente :"+Servlet.lista_Pacientes.get(i).getSexo());
				pw.println("<br><br>Peso Paciente :"+Servlet.lista_Pacientes.get(i).getPeso());
				pw.println("<br><br>IMC Paciente :"+Servlet.lista_Pacientes.get(i).getIMC());
				
			}

		}

		else
			pw.println("<br><br>LISTA VAZIA");
	}

}
