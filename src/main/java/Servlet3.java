

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Servlet3
 */
@WebServlet("/Servlet3")
public class Servlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Servlet3() {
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
		
		String nome;
		PrintWriter pw = response.getWriter();
		
		if (Servlet.lista_Pacientes.size() > 0) {

			
			nome = request.getParameter("del");
			for (int i = 0; i < Servlet.lista_Pacientes.size(); i++) {

				if (nome.equals(Servlet.lista_Pacientes.get(i).getNome())) {

					

					Servlet.lista_Pacientes.remove(i);
						pw.println("<br><br>CPF CANCELADO");
					}

					
				}

			}
			
		
	

		else 
		{System.out.println("Lista VAZIA!!!");}
		
	}

}
