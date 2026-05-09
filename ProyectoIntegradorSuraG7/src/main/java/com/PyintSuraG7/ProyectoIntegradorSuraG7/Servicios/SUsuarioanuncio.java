package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuarioanuncio;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.IUsuarioanuncio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SUsuarioanuncio
{
    @Autowired
    IUsuarioanuncio iUsuarioanuncio;

    public SUsuarioanuncio(IUsuarioanuncio iUsuarioanuncio)
    {
        this.iUsuarioanuncio = iUsuarioanuncio;
    }

    //Guardar
    public MUsuarioanuncio guardar(MUsuarioanuncio mUsuarioanuncio)throws Exception
    {
        try
        {
            return this.iUsuarioanuncio.save(mUsuarioanuncio);
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //Consulta general
    public List<MUsuarioanuncio>consultageneral() throws Exception
    {
        try
        {
            return this.iUsuarioanuncio.findAll();
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //Consulta individual por codigo
    public MUsuarioanuncio consultaindividualid(String ideusuario) throws Exception
    {
        try
        {
            Optional<MUsuarioanuncio>colaboradoranuncioencontrado=this.iUsuarioanuncio.findById(ideusuario);
            if (colaboradoranuncioencontrado.isPresent())
            {
                return colaboradoranuncioencontrado.get();
            }
            else
            {
                throw new Exception("El anuncio publicado por el usuario no esta creado");
            }
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //Eliminar
    public Boolean eliminar(String ideusuario) throws Exception
    {
        try
        {
            Optional<MUsuarioanuncio>anuncioencontrado=this.iUsuarioanuncio.findById(ideusuario);
            if (anuncioencontrado.isPresent())
            {
                this.iUsuarioanuncio.deleteById(ideusuario);
                return true;
            }
            else
            {
                throw new Exception("No se puede eliminar el anuncio por que no esta creado.");
            }
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //estado
    public MUsuarioanuncio anular(MUsuarioanuncio mUsuarioanuncio, String idcolaborador)throws Exception
    {
        try
        {
            Optional<MUsuarioanuncio>anuncioencontrado = this.iUsuarioanuncio.findById(idcolaborador);
            if (anuncioencontrado.isPresent())
            {
                MUsuarioanuncio nuevoregistro = anuncioencontrado.get();
                if (mUsuarioanuncio.getLeido().equals("Leido"))
                {
                    nuevoregistro.setLeido("Leido");
                }
                else
                {
                    nuevoregistro.setLeido("No leido");
                }
                return this.iUsuarioanuncio.save(nuevoregistro);
            }
            else
            {
                throw new Exception("No se puede cambiar el estado, intente de nuevo");
            }
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }
}