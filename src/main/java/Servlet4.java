
import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Servlet4
 */
@WebServlet("/Servlet4")
public class Servlet4 extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public Servlet4() {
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

        if (Servlet.lista_Pacientes.size() > 0) {

            String alt;
            String nome;
            String altu;
            String sexo;
            String peso;
            String imc;

            alt = request.getParameter("alt");
            nome = request.getParameter("Paciente");
            altu = request.getParameter("Altura");
            sexo = request.getParameter("Sexo");
            peso = request.getParameter("Peso");

            float p, d, resul;
            p = Float.parseFloat(altu);
            d = Float.parseFloat(peso);
            resul = (float) (d / (Math.pow(p, 2)));
            imc = Float.toString(resul);

            for (int i = 0; i < Servlet.lista_Pacientes.size(); i++) {

                if (alt.equals(Servlet.lista_Pacientes.get(i).getNome())) {

                    Servlet.lista_Pacientes.get(i).setNome(nome);
                    Servlet.lista_Pacientes.get(i).setAltura(altu);
                    Servlet.lista_Pacientes.get(i).setSexo(sexo);
                    Servlet.lista_Pacientes.get(i).setPeso(peso);
                    Servlet.lista_Pacientes.get(i).setIMC(imc);

                }
            }
        }

        else {
            System.out.println("Lista VAZIA!!!");
        }

    }

}
