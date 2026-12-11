package modelo;

public class EvaluadorMatematico {
    public static class Complejo {
        public final double re;
        public final double im;

        public Complejo(double re, double im) {
            this.re = re;
            this.im = im;
        }

        public boolean esReal() {
            return Math.abs(im) < 1e-12;
        }

        public Complejo sumar(Complejo o) {
            return new Complejo(this.re + o.re, this.im + o.im);
        }

        public Complejo restar(Complejo o) {
            return new Complejo(this.re - o.re, this.im - o.im);
        }

        public Complejo negar() {
            return new Complejo(-this.re, -this.im);
        }

        public Complejo multiplicar(Complejo o) {
            return new Complejo(
                this.re * o.re - this.im * o.im,
                this.re * o.im + this.im * o.re
            );
        }

        public Complejo dividir(Complejo o) {
            double denom = o.re * o.re + o.im * o.im;
            if (Math.abs(denom) < 1e-15) {
                throw new ArithmeticException("Error: División por cero");
            }
            return new Complejo(
                (this.re * o.re + this.im * o.im) / denom,
                (this.im * o.re - this.re * o.im) / denom
            );
        }

        public Complejo potencia(Complejo exp) {
            if (exp.esReal() && exp.re == Math.rint(exp.re) && Math.abs(exp.re) <= 1000) {
                int n = (int) exp.re;
                Complejo res = new Complejo(1, 0);
                Complejo base = (n < 0) ? new Complejo(1, 0).dividir(this) : this;
                int absN = Math.abs(n);
                for (int k = 0; k < absN; k++) {
                    res = res.multiplicar(base);
                }
                return res;
            }
            if (this.esReal() && exp.esReal()) {
                if (this.re < 0 && exp.re == 0.5) {
                    return new Complejo(0, Math.sqrt(-this.re));
                }
                double val = Math.pow(this.re, exp.re);
                if (Double.isNaN(val) || Double.isInfinite(val)) {
                    throw new ArithmeticException("Error: Operación indefinida");
                }
                return new Complejo(val, 0);
            }
            double r = Math.hypot(this.re, this.im);
            if (r < 1e-15) {
                return new Complejo(0, 0);
            }
            double theta = Math.atan2(this.im, this.re);
            double lnR = Math.log(r);
            double a = exp.re * lnR - exp.im * theta;
            double b = exp.re * theta + exp.im * lnR;
            double mag = Math.exp(a);
            return new Complejo(mag * Math.cos(b), mag * Math.sin(b));
        }

        public Complejo raizCuadrada() {
            if (this.esReal()) {
                if (this.re >= 0) {
                    return new Complejo(Math.sqrt(this.re), 0);
                } else {
                    return new Complejo(0, Math.sqrt(-this.re));
                }
            }
            double r = Math.hypot(this.re, this.im);
            double real = Math.sqrt((r + this.re) / 2.0);
            double imag = Math.signum(this.im) * Math.sqrt((r - this.re) / 2.0);
            return new Complejo(real, imag);
        }

        public String formatear() {
            double r = Math.abs(this.re) < 1e-12 ? 0.0 : this.re;
            double m = Math.abs(this.im) < 1e-12 ? 0.0 : this.im;

            if (m == 0.0) {
                return formatearNumero(r);
            }
            if (r == 0.0) {
                if (m == 1.0) return "i";
                if (m == -1.0) return "-i";
                return formatearNumero(m) + "i";
            }
            String signo = (m > 0) ? " + " : " - ";
            double absM = Math.abs(m);
            String parteImag = (absM == 1.0) ? "i" : formatearNumero(absM) + "i";
            return formatearNumero(r) + signo + parteImag;
        }

        private static String formatearNumero(double val) {
            if (Double.isNaN(val) || Double.isInfinite(val)) {
                throw new ArithmeticException("Error: Resultado indefinido");
            }
            if (Math.abs(val) < 1e12 && Math.abs(val) > 1e-7) {
                val = Math.round(val * 1e8) / 1e8;
            }
            if (val == (long) val) {
                return String.valueOf((long) val);
            }
            return String.valueOf(val);
        }
    }

    private static boolean esSubindice(int c) {
        return (c >= '₀' && c <= '₉')
                || c == 'ₐ' || c == 'ₑ' || c == 'ᵢ' || c == 'ₓ'
                || c == '₊' || c == '₋';
    }

    private static char subindiceANormal(char c) {
        if (c >= '₀' && c <= '₉') {
            return (char) ('0' + (c - '₀'));
        }
        switch (c) {
            case 'ₐ': return 'a';
            case 'ₑ': return 'e';
            case 'ᵢ': return 'i';
            case 'ₓ': return 'x';
            case '₊': return '+';
            case '₋': return '-';
            default: return c;
        }
    }

    private final String expr;
    private int pos = -1;
    private int ch;
    private final Complejo ans;
    private final double valorA;
    private final double valorX;

    private EvaluadorMatematico(String expr, Complejo ans, double valorA, double valorX) {
        this.expr = expr;
        this.ans = ans;
        this.valorA = valorA;
        this.valorX = valorX;
    }

    public static Complejo evaluar(String expresion, Complejo ans, double valorA, double valorX) {
        EvaluadorMatematico parser = new EvaluadorMatematico(expresion, ans, valorA, valorX);
        parser.siguienteChar();
        Complejo resultado = parser.parseExpresion();
        if (parser.pos < parser.expr.length()) {
            throw new IllegalArgumentException("Error de sintaxis cerca de '" + (char) parser.ch + "'");
        }
        return resultado;
    }

    public static String simplificarAlgebraico(String expresion, Complejo ans) {
        ParserAlgebraico parser = new ParserAlgebraico(expresion, ans);
        parser.siguienteChar();
        Polinomio resultado = parser.parseExpresion();
        if (parser.pos < parser.expr.length()) {
            throw new IllegalArgumentException("Error de sintaxis cerca de '" + (char) parser.ch + "'");
        }
        return resultado.formatear();
    }

    private void siguienteChar() {
        ch = (++pos < expr.length()) ? expr.charAt(pos) : -1;
    }

    private boolean consumir(int charEsperado) {
        while (ch == ' ') siguienteChar();
        if (ch == charEsperado) {
            siguienteChar();
            return true;
        }
        return false;
    }

    private String leerBaseSubindice() {
        while (ch == ' ') siguienteChar();
        StringBuilder sb = new StringBuilder();
        while (esSubindice(ch)) {
            sb.append(subindiceANormal((char) ch));
            siguienteChar();
        }
        return sb.toString();
    }

    private Complejo parseExpresion() {
        Complejo x = parseTermino();
        while (true) {
            if (consumir('+')) {
                x = x.sumar(parseTermino());
            } else if (consumir('-')) {
                x = x.restar(parseTermino());
            } else {
                return x;
            }
        }
    }

    private Complejo parseTermino() {
        Complejo x = parseUnario();
        while (true) {
            if (consumir('*')) {
                x = x.multiplicar(parseUnario());
            } else if (consumir('/')) {
                x = x.dividir(parseUnario());
            } else {
                while (ch == ' ') siguienteChar();
                if (ch != -1 && ch != '+' && ch != '-' && ch != ')' && ch != ',') {
                    x = x.multiplicar(parseUnario());
                } else {
                    return x;
                }
            }
        }
    }

    private Complejo parseUnario() {
        if (consumir('+')) return parseUnario();
        if (consumir('-')) return parseUnario().negar();
        return parsePotencia();
    }

    private Complejo parsePotencia() {
        Complejo x = parseAtomo();
        if (consumir('^')) {
            x = x.potencia(parseUnario());
        }
        return x;
    }

    private Complejo parseAtomo() {
        while (ch == ' ') siguienteChar();
        Complejo x;
        int inicioPos = this.pos;

        if (consumir('(')) {
            x = parseExpresion();
            if (!consumir(')')) {
                throw new IllegalArgumentException("Error: Falta paréntesis de cierre ')'");
            }
        } else if (consumir('√')) {
            x = parseArgumentoFuncion().raizCuadrada();
        } else if ((ch >= '0' && ch <= '9') || ch == '.') {
            while ((ch >= '0' && ch <= '9') || ch == '.') siguienteChar();
            String numStr = expr.substring(inicioPos, this.pos);
            try {
                x = new Complejo(Double.parseDouble(numStr), 0);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Error: Número mal formado '" + numStr + "'");
            }
        } else if (ch == 'π') {
            siguienteChar();
            x = new Complejo(Math.PI, 0);
        } else if (Character.isLetter(ch) && !esSubindice(ch)) {
            while (Character.isLetter(ch) && !esSubindice(ch)) siguienteChar();
            String nombre = expr.substring(inicioPos, this.pos);
            x = resolverIdentificador(nombre);
        } else {
            throw new IllegalArgumentException("Error de sintaxis en la expresión");
        }

        while (consumir('%')) {
            x = x.multiplicar(new Complejo(0.01, 0));
        }

        return x;
    }

    private Complejo parseArgumentoFuncion() {
        if (consumir('(')) {
            Complejo arg = parseExpresion();
            if (!consumir(')')) {
                throw new IllegalArgumentException("Error: Falta paréntesis de cierre ')'");
            }
            return arg;
        }
        return parseUnario();
    }

    private Complejo resolverIdentificador(String nombre) {
        switch (nombre) {
            case "sin": {
                Complejo arg = parseArgumentoFuncion();
                if (!arg.esReal()) throw new ArithmeticException("Error: sin() requiere argumento real");
                return new Complejo(Math.sin(arg.re), 0);
            }
            case "cos": {
                Complejo arg = parseArgumentoFuncion();
                if (!arg.esReal()) throw new ArithmeticException("Error: cos() requiere argumento real");
                return new Complejo(Math.cos(arg.re), 0);
            }
            case "tan": {
                Complejo arg = parseArgumentoFuncion();
                if (!arg.esReal()) throw new ArithmeticException("Error: tan() requiere argumento real");
                if (Math.abs(Math.cos(arg.re)) < 1e-15) {
                    throw new ArithmeticException("Error: Tangente indefinida");
                }
                return new Complejo(Math.tan(arg.re), 0);
            }
            case "log": {
                double base = 10.0;
                Complejo arg;
                String baseSub = leerBaseSubindice();

                if (!baseSub.isEmpty()) {
                    Complejo baseC = evaluar(baseSub, ans, valorA, valorX);
                    if (!baseC.esReal()) {
                        throw new ArithmeticException("Error: La base del logaritmo debe ser real");
                    }
                    base = baseC.re;
                    arg = parseArgumentoFuncion();
                } else if (consumir('_')) {
                    Complejo baseC = parseAtomo();
                    if (!baseC.esReal()) {
                        throw new ArithmeticException("Error: La base del logaritmo debe ser real");
                    }
                    base = baseC.re;
                    arg = parseArgumentoFuncion();
                } else if (consumir('(')) {
                    Complejo primero = parseExpresion();
                    if (consumir(',')) {
                        if (!primero.esReal()) {
                            throw new ArithmeticException("Error: La base del logaritmo debe ser real");
                        }
                        base = primero.re;
                        arg = parseExpresion();
                    } else {
                        arg = primero;
                    }
                    if (!consumir(')')) {
                        throw new IllegalArgumentException("Error: Falta paréntesis de cierre ')'");
                    }
                } else {
                    arg = parseUnario();
                }

                if (base <= 0 || Math.abs(base - 1.0) < 1e-12) {
                    throw new ArithmeticException("Error: La base del logaritmo debe ser > 0 y ≠ 1");
                }
                if (!arg.esReal() || arg.re <= 0) {
                    throw new ArithmeticException("Error: El argumento del logaritmo debe ser > 0");
                }
                return new Complejo(Math.log(arg.re) / Math.log(base), 0);
            }
            case "ln": {
                Complejo arg = parseArgumentoFuncion();
                if (!arg.esReal() || arg.re <= 0) {
                    throw new ArithmeticException("Error: ln() solo admite reales positivos");
                }
                return new Complejo(Math.log(arg.re), 0);
            }
            case "Ans":
                return ans;
            case "e":
                return new Complejo(Math.E, 0);
            case "i":
                return new Complejo(0, 1);
            case "a":
                return new Complejo(valorA, 0);
            case "x":
                return new Complejo(valorX, 0);
            default:
                throw new IllegalArgumentException("Error: Símbolo desconocido '" + nombre + "'");
        }
    }

    private static class ClaveTermino {
        final int expX;
        final int expA;
        final int imag;
        final String simb;

        ClaveTermino(int expX, int expA, int imag, String simb) {
            this.expX = expX;
            this.expA = expA;
            this.imag = imag;
            this.simb = (simb == null) ? "" : simb;
        }

        boolean esConstanteReal() {
            return expX == 0 && expA == 0 && imag == 0 && simb.isEmpty();
        }

        boolean esConstanteCompleja() {
            return expX == 0 && expA == 0 && simb.isEmpty();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ClaveTermino)) return false;
            ClaveTermino that = (ClaveTermino) o;
            return expX == that.expX && expA == that.expA && imag == that.imag && simb.equals(that.simb);
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(expX, expA, imag, simb);
        }
    }

    private static class Polinomio {
        private final java.util.Map<ClaveTermino, Double> terminos = new java.util.LinkedHashMap<>();

        static Polinomio constante(double c) {
            Polinomio p = new Polinomio();
            p.agregar(new ClaveTermino(0, 0, 0, ""), c);
            return p;
        }

        static Polinomio imaginario() {
            Polinomio p = new Polinomio();
            p.agregar(new ClaveTermino(0, 0, 1, ""), 1.0);
            return p;
        }

        static Polinomio variableX() {
            Polinomio p = new Polinomio();
            p.agregar(new ClaveTermino(1, 0, 0, ""), 1.0);
            return p;
        }

        static Polinomio variableA() {
            Polinomio p = new Polinomio();
            p.agregar(new ClaveTermino(0, 1, 0, ""), 1.0);
            return p;
        }

        static Polinomio simbolico(String exprSimbolica) {
            Polinomio p = new Polinomio();
            p.agregar(new ClaveTermino(0, 0, 0, exprSimbolica), 1.0);
            return p;
        }

        private void agregar(ClaveTermino clave, double coef) {
            if (Math.abs(coef) < 1e-12) return;
            double nuevo = terminos.getOrDefault(clave, 0.0) + coef;
            if (Math.abs(nuevo) < 1e-12) {
                terminos.remove(clave);
            } else {
                terminos.put(clave, nuevo);
            }
        }

        boolean esConstanteReal() {
            for (ClaveTermino k : terminos.keySet()) {
                if (!k.esConstanteReal()) return false;
            }
            return true;
        }

        boolean esConstanteCompleja() {
            for (ClaveTermino k : terminos.keySet()) {
                if (!k.esConstanteCompleja()) return false;
            }
            return true;
        }

        double valorReal() {
            return terminos.getOrDefault(new ClaveTermino(0, 0, 0, ""), 0.0);
        }

        double valorImag() {
            return terminos.getOrDefault(new ClaveTermino(0, 0, 1, ""), 0.0);
        }

        Polinomio sumar(Polinomio otro) {
            Polinomio res = new Polinomio();
            for (java.util.Map.Entry<ClaveTermino, Double> e : this.terminos.entrySet()) {
                res.agregar(e.getKey(), e.getValue());
            }
            for (java.util.Map.Entry<ClaveTermino, Double> e : otro.terminos.entrySet()) {
                res.agregar(e.getKey(), e.getValue());
            }
            return res;
        }

        Polinomio restar(Polinomio otro) {
            return this.sumar(otro.negar());
        }

        Polinomio negar() {
            Polinomio res = new Polinomio();
            for (java.util.Map.Entry<ClaveTermino, Double> e : this.terminos.entrySet()) {
                res.agregar(e.getKey(), -e.getValue());
            }
            return res;
        }

        Polinomio multiplicar(Polinomio otro) {
            Polinomio res = new Polinomio();
            for (java.util.Map.Entry<ClaveTermino, Double> e1 : this.terminos.entrySet()) {
                ClaveTermino k1 = e1.getKey();
                for (java.util.Map.Entry<ClaveTermino, Double> e2 : otro.terminos.entrySet()) {
                    ClaveTermino k2 = e2.getKey();
                    int sumaImag = k1.imag + k2.imag;
                    int nuevoImag = sumaImag % 2;
                    double signoImag = (sumaImag == 2) ? -1.0 : 1.0;

                    String nuevoSimb;
                    if (k1.simb.isEmpty()) nuevoSimb = k2.simb;
                    else if (k2.simb.isEmpty()) nuevoSimb = k1.simb;
                    else if (k1.simb.equals(k2.simb)) nuevoSimb = "(" + k1.simb + ")^2";
                    else nuevoSimb = k1.simb + "*" + k2.simb;

                    ClaveTermino nuevaClave = new ClaveTermino(
                            k1.expX + k2.expX,
                            k1.expA + k2.expA,
                            nuevoImag,
                            nuevoSimb
                    );
                    res.agregar(nuevaClave, e1.getValue() * e2.getValue() * signoImag);
                }
            }
            return res;
        }

        Polinomio dividir(Polinomio otro) {
            if (otro.terminos.isEmpty()) {
                throw new ArithmeticException("Error: División por cero");
            }
            if (otro.esConstanteCompleja()) {
                Complejo num = new Complejo(1, 0);
                Complejo den = new Complejo(otro.valorReal(), otro.valorImag());
                Complejo inv = num.dividir(den);
                Polinomio invPoly = Polinomio.constante(inv.re).sumar(
                        Polinomio.imaginario().multiplicar(Polinomio.constante(inv.im))
                );
                return this.multiplicar(invPoly);
            }
            if (otro.terminos.size() == 1) {
                java.util.Map.Entry<ClaveTermino, Double> divEntry = otro.terminos.entrySet().iterator().next();
                ClaveTermino kd = divEntry.getKey();
                double cd = divEntry.getValue();
                Polinomio res = new Polinomio();

                for (java.util.Map.Entry<ClaveTermino, Double> e : this.terminos.entrySet()) {
                    ClaveTermino kn = e.getKey();
                    double cn = e.getValue();
                    int nuevoImag = kn.imag - kd.imag;
                    double signo = 1.0;
                    if (nuevoImag < 0) {
                        nuevoImag = 1;
                        signo = -1.0;
                    }

                    String nuevoSimb;
                    if (kd.simb.isEmpty()) {
                        nuevoSimb = kn.simb;
                    } else if (kn.simb.equals(kd.simb)) {
                        nuevoSimb = "";
                    } else if (kn.simb.isEmpty()) {
                        nuevoSimb = "1/" + kd.simb;
                    } else {
                        nuevoSimb = kn.simb + "/" + kd.simb;
                    }

                    res.agregar(
                            new ClaveTermino(kn.expX - kd.expX, kn.expA - kd.expA, nuevoImag, nuevoSimb),
                            (cn / cd) * signo
                    );
                }
                return res;
            }
            String numTxt = (this.terminos.size() > 1) ? "(" + this.formatear() + ")" : this.formatear();
            String denTxt = "(" + otro.formatear() + ")";
            return Polinomio.simbolico(numTxt + " / " + denTxt);
        }

        Polinomio potencia(Polinomio exp) {
            if (!exp.esConstanteReal()) {
                return Polinomio.simbolico("(" + this.formatear() + ")^(" + exp.formatear() + ")");
            }
            double nVal = exp.valorReal();
            if (this.esConstanteCompleja()) {
                Complejo base = new Complejo(this.valorReal(), this.valorImag());
                Complejo resC = base.potencia(new Complejo(nVal, 0));
                return Polinomio.constante(resC.re).sumar(
                        Polinomio.imaginario().multiplicar(Polinomio.constante(resC.im))
                );
            }
            if (nVal == Math.rint(nVal) && nVal >= 0 && nVal <= 20) {
                int n = (int) nVal;
                Polinomio res = Polinomio.constante(1.0);
                for (int k = 0; k < n; k++) {
                    res = res.multiplicar(this);
                }
                return res;
            }
            if (this.terminos.size() == 1) {
                java.util.Map.Entry<ClaveTermino, Double> e = this.terminos.entrySet().iterator().next();
                ClaveTermino k = e.getKey();
                if (k.imag == 0 && k.simb.isEmpty() && nVal == Math.rint(nVal)) {
                    int n = (int) nVal;
                    Polinomio res = new Polinomio();
                    res.agregar(new ClaveTermino(k.expX * n, k.expA * n, 0, ""), Math.pow(e.getValue(), n));
                    return res;
                }
            }
            return Polinomio.simbolico("(" + this.formatear() + ")^" + Complejo.formatearNumero(nVal));
        }

        Polinomio raizCuadrada() {
            if (this.esConstanteCompleja()) {
                Complejo base = new Complejo(this.valorReal(), this.valorImag());
                Complejo resC = base.raizCuadrada();
                return Polinomio.constante(resC.re).sumar(
                        Polinomio.imaginario().multiplicar(Polinomio.constante(resC.im))
                );
            }
            if (this.terminos.size() == 1) {
                java.util.Map.Entry<ClaveTermino, Double> e = this.terminos.entrySet().iterator().next();
                ClaveTermino k = e.getKey();
                double c = e.getValue();
                if (c >= 0 && k.imag == 0 && k.simb.isEmpty() && k.expX % 2 == 0 && k.expA % 2 == 0) {
                    Polinomio res = new Polinomio();
                    res.agregar(new ClaveTermino(k.expX / 2, k.expA / 2, 0, ""), Math.sqrt(c));
                    return res;
                }
            }
            return Polinomio.simbolico("√(" + this.formatear() + ")");
        }

        String formatear() {
            StringBuilder sb = new StringBuilder();
            boolean primero = true;

            for (java.util.Map.Entry<ClaveTermino, Double> e : terminos.entrySet()) {
                double coef = e.getValue();
                if (Math.abs(coef) < 1e-12) continue;

                ClaveTermino k = e.getKey();
                if (primero) {
                    if (coef < 0) sb.append("-");
                    primero = false;
                } else {
                    sb.append(coef < 0 ? " - " : " + ");
                }

                double absC = Math.abs(coef);
                boolean tieneParteLiteral = (k.expX != 0 || k.expA != 0 || k.imag != 0 || !k.simb.isEmpty());
                if (!tieneParteLiteral || Math.abs(absC - 1.0) > 1e-12) {
                    sb.append(Complejo.formatearNumero(absC));
                }

                if (k.expX == 1) sb.append("x");
                else if (k.expX != 0) sb.append("x^").append(k.expX);

                if (k.expA == 1) sb.append("a");
                else if (k.expA != 0) sb.append("a^").append(k.expA);

                if (!k.simb.isEmpty()) sb.append(k.simb);
                if (k.imag == 1) sb.append("i");
            }

            return sb.length() == 0 ? "0" : sb.toString();
        }
    }

    private static class ParserAlgebraico {
        private final String expr;
        private int pos = -1;
        private int ch;
        private final Complejo ans;

        ParserAlgebraico(String expr, Complejo ans) {
            this.expr = expr;
            this.ans = ans;
        }

        void siguienteChar() {
            ch = (++pos < expr.length()) ? expr.charAt(pos) : -1;
        }

        boolean consumir(int charEsperado) {
            while (ch == ' ') siguienteChar();
            if (ch == charEsperado) {
                siguienteChar();
                return true;
            }
            return false;
        }

        String leerBaseSubindice() {
            while (ch == ' ') siguienteChar();
            StringBuilder sb = new StringBuilder();
            while (esSubindice(ch)) {
                sb.append(subindiceANormal((char) ch));
                siguienteChar();
            }
            return sb.toString();
        }

        Polinomio parseExpresion() {
            Polinomio x = parseTermino();
            while (true) {
                if (consumir('+')) {
                    x = x.sumar(parseTermino());
                } else if (consumir('-')) {
                    x = x.restar(parseTermino());
                } else {
                    return x;
                }
            }
        }

        Polinomio parseTermino() {
            Polinomio x = parseProductoImplicito();
            while (true) {
                if (consumir('*')) {
                    x = x.multiplicar(parseProductoImplicito());
                } else if (consumir('/')) {
                    x = x.dividir(parseProductoImplicito());
                } else {
                    return x;
                }
            }
        }

        Polinomio parseProductoImplicito() {
            Polinomio x = parseUnario();
            while (true) {
                while (ch == ' ') siguienteChar();
                if (ch != -1 && ch != '+' && ch != '-' && ch != '*' && ch != '/' && ch != ')' && ch != ',') {
                    x = x.multiplicar(parseUnario());
                } else {
                    return x;
                }
            }
        }

        Polinomio parseUnario() {
            if (consumir('+')) return parseUnario();
            if (consumir('-')) return parseUnario().negar();
            return parsePotencia();
        }

        Polinomio parsePotencia() {
            Polinomio x = parseAtomo();
            if (consumir('^')) {
                x = x.potencia(parseUnario());
            }
            return x;
        }

        Polinomio parseAtomo() {
            while (ch == ' ') siguienteChar();
            Polinomio x;
            int inicioPos = this.pos;

            if (consumir('(')) {
                x = parseExpresion();
                if (!consumir(')')) {
                    throw new IllegalArgumentException("Error: Falta paréntesis de cierre ')'");
                }
            } else if (consumir('√')) {
                x = parseArgumentoFuncion().raizCuadrada();
            } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                while ((ch >= '0' && ch <= '9') || ch == '.') siguienteChar();
                String numStr = expr.substring(inicioPos, this.pos);
                try {
                    x = Polinomio.constante(Double.parseDouble(numStr));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Error: Número mal formado '" + numStr + "'");
                }
            } else if (ch == 'π') {
                siguienteChar();
                x = Polinomio.constante(Math.PI);
            } else if (Character.isLetter(ch) && !esSubindice(ch)) {
                while (Character.isLetter(ch) && !esSubindice(ch)) siguienteChar();
                String nombre = expr.substring(inicioPos, this.pos);
                x = resolverIdentificador(nombre);
            } else {
                throw new IllegalArgumentException("Error de sintaxis en la expresión");
            }

            while (consumir('%')) {
                x = x.multiplicar(Polinomio.constante(0.01));
            }
            return x;
        }

        Polinomio parseArgumentoFuncion() {
            if (consumir('(')) {
                Polinomio arg = parseExpresion();
                if (!consumir(')')) {
                    throw new IllegalArgumentException("Error: Falta paréntesis de cierre ')'");
                }
                return arg;
            }
            return parseUnario();
        }

        Polinomio resolverIdentificador(String nombre) {
            switch (nombre) {
                case "x":
                    return Polinomio.variableX();
                case "a":
                    return Polinomio.variableA();
                case "i":
                    return Polinomio.imaginario();
                case "e":
                    return Polinomio.constante(Math.E);
                case "Ans":
                    return Polinomio.constante(ans.re).sumar(
                            Polinomio.imaginario().multiplicar(Polinomio.constante(ans.im))
                    );
                case "log": {
                    Polinomio basePoly = Polinomio.constante(10.0);
                    String baseSub = leerBaseSubindice();
                    boolean tieneBaseCustom = false;
                    Polinomio arg;

                    if (!baseSub.isEmpty()) {
                        ParserAlgebraico pBase = new ParserAlgebraico(baseSub, ans);
                        pBase.siguienteChar();
                        basePoly = pBase.parseExpresion();
                        tieneBaseCustom = true;
                        arg = parseArgumentoFuncion();
                    } else if (consumir('_')) {
                        basePoly = parseAtomo();
                        tieneBaseCustom = true;
                        arg = parseArgumentoFuncion();
                    } else if (consumir('(')) {
                        Polinomio primero = parseExpresion();
                        if (consumir(',')) {
                            basePoly = primero;
                            tieneBaseCustom = true;
                            arg = parseExpresion();
                        } else {
                            arg = primero;
                        }
                        if (!consumir(')')) {
                            throw new IllegalArgumentException("Error: Falta paréntesis de cierre ')'");
                        }
                    } else {
                        arg = parseUnario();
                    }

                    if (basePoly.esConstanteReal() && arg.esConstanteReal()) {
                        double b = basePoly.valorReal();
                        double v = arg.valorReal();
                        if (b <= 0 || Math.abs(b - 1.0) < 1e-12) {
                            throw new ArithmeticException("Error: La base del logaritmo debe ser > 0 y ≠ 1");
                        }
                        if (v <= 0) {
                            throw new ArithmeticException("Error: El argumento del logaritmo debe ser > 0");
                        }
                        return Polinomio.constante(Math.log(v) / Math.log(b));
                    }

                    String prefijo = tieneBaseCustom ? "log_" + basePoly.formatear() : "log";
                    return Polinomio.simbolico(prefijo + "(" + arg.formatear() + ")");
                }
                case "sin":
                case "cos":
                case "tan":
                case "ln": {
                    Polinomio arg = parseArgumentoFuncion();
                    if (arg.esConstanteReal()) {
                        double v = arg.valorReal();
                        switch (nombre) {
                            case "sin": return Polinomio.constante(Math.sin(v));
                            case "cos": return Polinomio.constante(Math.cos(v));
                            case "tan":
                                if (Math.abs(Math.cos(v)) < 1e-15) throw new ArithmeticException("Error: Tangente indefinida");
                                return Polinomio.constante(Math.tan(v));
                            case "ln":
                                if (v <= 0) throw new ArithmeticException("Error: ln() solo admite reales positivos");
                                return Polinomio.constante(Math.log(v));
                        }
                    }
                    return Polinomio.simbolico(nombre + "(" + arg.formatear() + ")");
                }
                default:
                    throw new IllegalArgumentException("Error: Símbolo desconocido '" + nombre + "'");
            }
        }
    }
}