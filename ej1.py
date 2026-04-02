def solucionar_enrutamiento():
    nrutas = int(input("Ingrese numero de rutas: "))
    rutas = [input() for _ in range(nrutas)]
    rutasplit = []
    for ruta in rutas:
        nuevo = ruta.split(" ")
        rutasplit.append(nuevo)
    mtransiciones = int(input("Ingrese el numero de transiciones: "))
    transiciones = [input() for _ in range(mtransiciones)]
    retorno = []
    for transicion in transiciones:
        ispresent = False
        if transicion == "/":
            for rp in rutasplit:
                if transicion in rp:
                    retorno.append(rp[1])
        else:
            nuevotran = transicion.split("/")
            for rutasp in rutasplit:
                if len(nuevotran)>2:
                    if nuevotran[1] in rutasp[0]:
                        retorno.append(rutasp[1]+" "+nuevotran[2])
                        ispresent = True
                else:
                    if nuevotran[1] in rutasp[0]:
                        retorno.append(rutasp[1])         
                        ispresent = True

            if ispresent == False:
                retorno.append("404 Not Found")
    print(retorno)            




if __name__ == "__main__":
    solucionar_enrutamiento()
