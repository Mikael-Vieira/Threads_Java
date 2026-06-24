import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Persistencia {

    private Conexao C1;

    public Persistencia() {
        this.C1 = new Conexao();
    }

    public void Conecta(String Servidor, String Porta,
                        String Database, String Usuario, String Senha) {
        this.C1.Conecta(Servidor, Porta, Database, Usuario, Senha);
    }
    
    public List<Cargo> BuscarCargo(){
    	List<Cargo> listaCargo = new ArrayList<>();
    	String SQL = "SELECT * FROM Cargo;";
    	ResultSet result = C1.ExecutaConsulta(SQL);
    	
    	try {
    		while(result.next()) {
    			Cargo cargo = new Cargo();
    			cargo.setIdCargo(result.getInt("idCargo"));
    			cargo.setDescricao(result.getString("Descricao"));
    			listaCargo.add(cargo);
    		}
    	}
    	catch(SQLException e) {
    		e.printStackTrace();
    	}
    	
    	return listaCargo;
    }
    
    public List<Pessoa> BuscaNome(){
    	List<Pessoa> listaNome = new ArrayList<>();
    	String SQL = "SELECT * FROM Funcionario;";
    	ResultSet result = C1.ExecutaConsulta(SQL);
    	
    	try {
    		while(result.next()) {
    			Pessoa pessoa = new Pessoa();
    			pessoa.setNome(result.getString("Nome"));
    			pessoa.setIdFuncionario(result.getInt("idFuncionario"));
    			pessoa.setCpf(result.getString("CPF"));
    			pessoa.setEmail(result.getString("email"));
    			pessoa.setIdCargo(result.getInt("idCargo"));
    			
    			listaNome.add(pessoa);
    		}
    	}
    	catch(SQLException e) {
    		e.printStackTrace();
    	}
    	
    	return listaNome;
    }
    
    public int QuantidadeAtividadesPorCargo(int idCargo) {
        int quantidade = 0;

        String SQL =
            "SELECT COUNT(*) AS Quantidade " +
            "FROM Atividade A " +
            "INNER JOIN Funcionario F ON A.idExecutor = F.idFuncionario " +
            "WHERE F.idCargo = " + idCargo;

        ResultSet result = C1.ExecutaConsulta(SQL);

        try {
            if(result.next()) {
                quantidade = result.getInt("Quantidade");
            }
        }
        catch(SQLException e) {
            e.printStackTrace();
        }

        return quantidade;
    }
    ///////////////////////////////////////////////////////////////
    /// 
    /// 
    /// 
    /// 
    /// 

    public int BuscaAtividadesPorCargo(String descricaoCargo) {
        String SQL = "SELECT COUNT(*) FROM atividade a " +
                     "JOIN funcionario f ON (a.idExecutor = f.idFuncionario OR a.idCoordenador = f.idFuncionario) " +
                     "JOIN cargo c ON f.idCargo = c.idCargo " +
                     "WHERE c.Descricao LIKE '%" + descricaoCargo + "%';";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        int total = 0;
        try {
            if (Resultado.next()) {
                total = Resultado.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int BuscaTotalAtividadesPorFuncionario(String nomeFuncionario) {
        String SQL = "SELECT COUNT(*) FROM atividade a " +
                     "JOIN funcionario f ON (a.idExecutor = f.idFuncionario OR a.idCoordenador = f.idFuncionario) " +
                     "WHERE f.Nome LIKE '%" + nomeFuncionario + "%';";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        int total = 0;
        try {
            if (Resultado.next()) {
                total = Resultado.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int BuscaAtividadesNaoFinalizadasPorFuncionario(String nomeFuncionario) {
        String SQL = "SELECT COUNT(*) FROM atividade a " +
                     "JOIN funcionario f ON (a.idExecutor = f.idFuncionario OR a.idCoordenador = f.idFuncionario) " +
                     "WHERE f.Nome LIKE '%" + nomeFuncionario + "%' " +
                     "AND a.DataExecucao IS NULL;";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        int total = 0;
        try {
            if (Resultado.next()) {
                total = Resultado.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int BuscaAtividadesPorPeriodo(String dataInicial, String dataFinal) {
        String SQL = "SELECT COUNT(*) FROM atividade " +
                     "WHERE DataCriacao BETWEEN '" + dataInicial + " 00:00:00' AND '" + dataFinal + " 23:59:59';";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        int total = 0;
        try {
            if (Resultado.next()) {
                total = Resultado.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int BuscaAtividadesNaoFinalizadasPorPeriodo(String dataInicial, String dataFinal) {
        String SQL = "SELECT COUNT(*) FROM atividade " +
                     "WHERE DataCriacao BETWEEN '" + dataInicial + " 00:00:00' AND '" + dataFinal + " 23:59:59' " +
                     "AND DataExecucao IS NULL;";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        int total = 0;
        try {
            if (Resultado.next()) {
                total = Resultado.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public String BuscaFuncionarioMaisAtivoNoPeriodo(String dataInicial, String dataFinal) {
        String SQL = "SELECT f.Nome FROM atividade a " +
                     "JOIN funcionario f ON a.idExecutor = f.idFuncionario " +
                     "WHERE a.DataCriacao BETWEEN '" + dataInicial + " 00:00:00' AND '" + dataFinal + " 23:59:59' " +
                     "GROUP BY f.Nome " +
                     "ORDER BY COUNT(*) DESC LIMIT 1;";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        String nome = "Nenhum";
        try {
            if (Resultado.next()) {
                nome = Resultado.getString("Nome");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nome;
    }
    
    public int BuscaQtdAtividadesFuncionarioMaisAtivo(String dataInicial, String dataFinal) {
        String SQL = "SELECT COUNT(*) AS total FROM atividade a " +
                     "WHERE a.DataCriacao BETWEEN '" + dataInicial + " 00:00:00' AND '" + dataFinal + " 23:59:59' " +
                     "GROUP BY a.idExecutor " +
                     "ORDER BY total DESC LIMIT 1;";

        ResultSet Resultado = this.C1.ExecutaConsulta(SQL);
        int total = 0;
        try {
            if (Resultado.next()) {
                total = Resultado.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }
}