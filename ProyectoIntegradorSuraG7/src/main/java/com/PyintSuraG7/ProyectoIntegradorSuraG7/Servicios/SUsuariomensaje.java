package com.PyintSuraG7.ProyectoIntegradorSuraG7.Servicios;

import com.PyintSuraG7.ProyectoIntegradorSuraG7.Modelo.MUsuariomensaje;
import com.PyintSuraG7.ProyectoIntegradorSuraG7.Repositorio.IUsuariomensaje;
import org.aspectj.apache.bcel.generic.MULTIANEWARRAY;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SUsuariomensaje
{
    @Autowired
    IUsuariomensaje iUsuariomensaje;

    public SUsuariomensaje(IUsuariomensaje iUsuariomensaje)
    {
        this.iUsuariomensaje = iUsuariomensaje;
    }

    //Guardar
    public MUsuariomensaje guardar(MUsuariomensaje mUsuariomensaje)throws Exception
    {
        try
        {
            return this.iUsuariomensaje.save(mUsuariomensaje);
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //Consulta general
    public List<MUsuariomensaje>consultageneral()throws Exception
    {
        try
        {
            return this.iUsuariomensaje.findAll();
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //Consulta individual por codigo
    public MUsuariomensaje consultaindividualid(String ideusuario)throws Exception
    {
        try
        {
            Optional<MUsuariomensaje>mensajeencontrado=this.iUsuariomensaje.findById(ideusuario);
            if (mensajeencontrado.isPresent())
            {
                return mensajeencontrado.get();
            }
            else
            {
                throw new Exception("El mensaje no se encuentra en la base de datos. ");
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
            Optional<MUsuariomensaje>mensajeencontrado=this.iUsuariomensaje.findById(ideusuario);
            if (mensajeencontrado.isPresent())
            {
                this.iUsuariomensaje.deleteById(ideusuario);
                return true;
            }
            else
            {
                throw new Exception("No se puede eliminar el mensaje, intente nuevamente");
            }
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }

    //Anular
    public MUsuariomensaje anular(MUsuariomensaje mUsuariomensaje, String ideusuario) throws Exception
    {
        try
        {
            Optional<MUsuariomensaje>mensajeencontrado=this.iUsuariomensaje.findById(ideusuario);
            if (mensajeencontrado.isPresent())
            {
                MUsuariomensaje nuevoregistro = mensajeencontrado.get();
                if (mUsuariomensaje.getActivousuariomensaje().equals("True"))
                {
                    nuevoregistro.setActivousuariomensaje("True");
                }
                else
                {
                    nuevoregistro.setActivousuariomensaje("False");
                }
                return this.iUsuariomensaje.save(nuevoregistro);
            }
            else
            {
                throw new Exception("No se puede anular el mensaje, intente nuevamente");
            }
        }
        catch (Exception error)
        {
            throw new Exception(error.getMessage());
        }
    }
}