
import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Servlet
 */
@WebServlet("/Servlet")
public class Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public static ArrayList<Paciente> lista_Pacientes = new ArrayList<Paciente>();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public Servlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);

		String nome;
		String alt;
		String sexo;
		String peso;
		String imc;

		float p, d, resul;
		p = Float.parseFloat(alt);
		d = Float.parseFloat(peso);

		resul = (float) (d / (Math.pow(p, 2)));

		imc = Float.toString(resul);

		// CADASTRAR
		nome = request.getParameter("Paciente");
		alt = request.getParameter("Altura");
		sexo = request.getParameter("Sexo");
		peso = request.getParameter("Peso");

		Paciente P = new Paciente(nome, alt, sexo, peso, imc);
		lista_Pacientes.add(P);

	}

}
