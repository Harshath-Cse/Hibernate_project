Properties props=new Properties();
        try(InputStream input=Thread.currentThread().getContextClassLoader().getResourceAsStream("h2.properties")){
        props.load(input);
        }
                catch (IOExc