package vista;

public class FrmMain extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmMain.class.getName());
    private static final char SLOT_VACIO = '□';

    private modelo.EvaluadorMatematico.Complejo ultimoAns = new modelo.EvaluadorMatematico.Complejo(0, 0);
    private double variableA = 5.0;
    private double variableX = 2.0;
    private boolean aAsignadaManualmente = false;
    private boolean xAsignadaManualmente = false;
    private int idUsuarioActivo = 1;
    private java.util.List<modelo.Usuarios> listaUsuarios = new java.util.ArrayList<>();
    private final java.util.List<SlotLog> slotsLogActivos = new java.util.ArrayList<>();
    private boolean actualizandoPantalla = false;

    private static class SlotLog {
        final int idxLog;
        final int baseStart;
        final int baseEnd;
        final int argStart;
        final int argEnd;

        SlotLog(int idxLog, int baseStart, int baseEnd, int argStart, int argEnd) {
            this.idxLog = idxLog;
            this.baseStart = baseStart;
            this.baseEnd = baseEnd;
            this.argStart = argStart;
            this.argEnd = argEnd;
        }
    }

    private static class PintorBrilloSlot implements javax.swing.text.Highlighter.HighlightPainter {
        private final boolean activo;

        PintorBrilloSlot(boolean activo) {
            this.activo = activo;
        }

        @Override
        public void paint(java.awt.Graphics g, int p0, int p1, java.awt.Shape bounds, javax.swing.text.JTextComponent c) {
            try {
                java.awt.geom.Rectangle2D r0 = c.modelToView2D(p0);
                java.awt.geom.Rectangle2D r1 = c.modelToView2D(p1);
                if (r0 == null || r1 == null) return;

                int x = (int) Math.min(r0.getX(), r1.getX()) - 2;
                int y = (int) Math.min(r0.getY(), r1.getY()) + 1;
                int w = Math.max(14, (int) Math.abs(r1.getX() - r0.getX()) + 4);
                int h = (int) Math.max(r0.getHeight(), r1.getHeight()) - 2;

                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                if (activo) {
                    g2.setColor(new java.awt.Color(0, 180, 255, 45));
                    g2.fillRoundRect(x - 2, y - 2, w + 4, h + 4, 8, 8);
                    g2.setColor(new java.awt.Color(0, 135, 230, 85));
                    g2.fillRoundRect(x, y, w, h, 6, 6);
                    g2.setColor(new java.awt.Color(90, 220, 255, 235));
                    g2.setStroke(new java.awt.BasicStroke(1.5f));
                    g2.drawRoundRect(x, y, w, h, 6, 6);
                } else {
                    g2.setColor(new java.awt.Color(255, 255, 255, 20));
                    g2.fillRoundRect(x, y, w, h, 6, 6);
                    g2.setColor(new java.awt.Color(110, 185, 225, 110));
                    g2.setStroke(new java.awt.BasicStroke(1.0f));
                    g2.drawRoundRect(x, y, w, h, 6, 6);
                }
                g2.dispose();
            } catch (javax.swing.text.BadLocationException ignored) {
            }
        }
    }

    public FrmMain() {
        initComponents();
        setTitle("Calculadora Científica");
        cargarIconoVentana();
        setLocationRelativeTo(null);
        configurarEstilosVisuales();
        estilizarComboUsuarios();
        cargarUsuariosEnCombo();
        cargarVariablesDesdeBD();
        configurarSoporteSlotsLog();
        configurarEventosBotones();
        configurarEventosBarraSuperior();
        iniciarEstilosHover();
    }

    private void cargarIconoVentana() {
        try {
            java.net.URL url = getClass().getResource("/vista/ImagenCalcu.png");
            if (url != null) {
                java.awt.image.BufferedImage original = javax.imageio.ImageIO.read(url);
                if (original != null) {
                    int[] tamanos = {16, 24, 32, 64, 128};
                    java.util.List<java.awt.Image> iconos = new java.util.ArrayList<>();
                    for (int t : tamanos) {
                        java.awt.image.BufferedImage escalado = new java.awt.image.BufferedImage(
                                t, t, java.awt.image.BufferedImage.TYPE_INT_ARGB);
                        java.awt.Graphics2D g2 = escalado.createGraphics();
                        g2.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION,
                                java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                        g2.drawImage(original, 0, 0, t, t, null);
                        g2.dispose();
                        iconos.add(escalado);
                    }
                    setIconImages(iconos);
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudo cargar el icono de la ventana: " + e.getMessage());
        }
    }

    private void configurarEstilosVisuales() {
        javax.swing.JButton[] todosLosBotones = {
            Num0, Num1, Num2, Num3, Num4, Num5, Num6, Num7, Num8, Num9,
            btnSin, btnCos, btnTan, btnBorrar, btnLimpiar, btnRaiz, btnPotencia,
            btnLog, btnLn, btnMult, btnDiv, btnPi, btnPunto, btnSuma, btnResta,
            btnImaginario, btnEuler, btnParIzq, btnParDer, btnIgual,
            btnVarX, btnVarA, btnAns, btnPorcentaje, btnSigno,
            lblUsuario, btnMenuHistorial, btnMenuGraficas, Salir
        };

        java.awt.Cursor cursorMano = new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR);

        for (javax.swing.JButton btn : todosLosBotones) {
            btn.setOpaque(true);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setCursor(cursorMano);
        }

        javax.swing.JButton[] constantesYVariables = {btnPi, btnEuler, btnImaginario, btnVarX, btnVarA};
        for (javax.swing.JButton btn : constantesYVariables) {
            btn.setForeground(new java.awt.Color(100, 210, 255));
        }

        javax.swing.JButton[] botonesBarra = {lblUsuario, btnMenuHistorial, btnMenuGraficas, Salir};
        for (javax.swing.JButton btn : botonesBarra) {
            btn.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 10, 4, 10));
        }

        Pantalla.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)),
            javax.swing.BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        Pantalla.setCaretColor(new java.awt.Color(90, 220, 255));
    }

    private void estilizarComboUsuarios() {
        java.awt.Color fondoOscuro = new java.awt.Color(22, 24, 28);
        java.awt.Color fondoHover = new java.awt.Color(42, 46, 54);
        java.awt.Color azulSeleccion = new java.awt.Color(0, 120, 215);
        java.awt.Color bordeGris = new java.awt.Color(62, 62, 68);

        javax.swing.UIDefaults defaults = new javax.swing.UIDefaults();
        javax.swing.Painter<javax.swing.JComponent> pintorNormal = (g, c, w, h) -> {
            g.setColor(fondoOscuro);
            g.fillRect(0, 0, w, h);
            g.setColor(bordeGris);
            g.drawRect(0, 0, w - 1, h - 1);
            g.setColor(java.awt.Color.WHITE);
            int cx = w - 12;
            int cy = h / 2 - 2;
            g.fillPolygon(new int[]{cx - 4, cx + 4, cx}, new int[]{cy, cy, cy + 5}, 3);
        };
        javax.swing.Painter<javax.swing.JComponent> pintorHover = (g, c, w, h) -> {
            g.setColor(fondoHover);
            g.fillRect(0, 0, w, h);
            g.setColor(bordeGris);
            g.drawRect(0, 0, w - 1, h - 1);
            g.setColor(java.awt.Color.WHITE);
            int cx = w - 12;
            int cy = h / 2 - 2;
            g.fillPolygon(new int[]{cx - 4, cx + 4, cx}, new int[]{cy, cy, cy + 5}, 3);
        };

        defaults.put("ComboBox[Enabled].backgroundPainter", pintorNormal);
        defaults.put("ComboBox[Focused].backgroundPainter", pintorNormal);
        defaults.put("ComboBox[MouseOver].backgroundPainter", pintorHover);
        defaults.put("ComboBox[Focused+MouseOver].backgroundPainter", pintorHover);
        defaults.put("ComboBox[Pressed].backgroundPainter", pintorHover);

        jComboBox1.putClientProperty("Nimbus.Overrides", defaults);
        jComboBox1.putClientProperty("Nimbus.Overrides.InheritDefaults", Boolean.TRUE);
        jComboBox1.setForeground(java.awt.Color.WHITE);
        jComboBox1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jComboBox1.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(
                    javax.swing.JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                javax.swing.JLabel lbl = (javax.swing.JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                lbl.setOpaque(true);
                lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));

                if (index == -1) {
                    lbl.setBackground(fondoOscuro);
                    lbl.setForeground(java.awt.Color.WHITE);
                    lbl.setBorder(javax.swing.BorderFactory.createEmptyBorder(3, 8, 3, 22));
                } else if (isSelected) {
                    lbl.setBackground(azulSeleccion);
                    lbl.setForeground(java.awt.Color.WHITE);
                    lbl.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
                } else {
                    lbl.setBackground(fondoOscuro);
                    lbl.setForeground(new java.awt.Color(230, 230, 235));
                    lbl.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
                }
                return lbl;
            }
        });
    }

    private void cargarUsuariosEnCombo() {
        jComboBox1.removeAllItems();
        listaUsuarios.clear();

        try {
            modelo.AdminUsuariosDB adminUser = new modelo.AdminUsuariosDB();
            for (Object obj : adminUser.listarTodo()) {
                modelo.Usuarios u = (modelo.Usuarios) obj;
                listaUsuarios.add(u);
                jComboBox1.addItem(u.getNombre_usuario());
            }

            if (!listaUsuarios.isEmpty()) {
                idUsuarioActivo = listaUsuarios.get(0).getId_usuario();
            }
        } catch (Exception e) {
            jComboBox1.addItem("usuarios");
            System.out.println("Aviso al cargar usuarios: " + e.getMessage());
        }
    }

    private void configurarEventosBarraSuperior() {
        jComboBox1.addActionListener(e -> {
            int indice = jComboBox1.getSelectedIndex();
            if (indice >= 0 && indice < listaUsuarios.size()) {
                idUsuarioActivo = listaUsuarios.get(indice).getId_usuario();
            }
        });

        btnMenuHistorial.addActionListener(e -> {
            FrmDiagAdministrarHistorial dialog = new FrmDiagAdministrarHistorial(this, true, idUsuarioActivo);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);

            if (dialog.getExpresionSeleccionada() != null) {
                Pantalla.setText(dialog.getExpresionSeleccionada());
                Pantalla.setCaretPosition(Pantalla.getText().length());
                actualizarBrillosLog();
            }
        });
    }

    private void iniciarEstilosHover() {
        javax.swing.JButton[] numeros = {Num0, Num1, Num2, Num3, Num4, Num5, Num6, Num7, Num8, Num9};
        aplicarEfectoHover(numeros, new java.awt.Color(45, 45, 50), new java.awt.Color(68, 68, 76));

        javax.swing.JButton[] funciones = {
            btnSin, btnCos, btnTan, btnRaiz, btnPotencia, btnLog, btnLn,
            btnMult, btnDiv, btnPi, btnPunto, btnSuma, btnResta,
            btnImaginario, btnEuler, btnParIzq, btnParDer,
            btnVarX, btnVarA, btnAns, btnPorcentaje, btnSigno
        };
        aplicarEfectoHover(funciones, new java.awt.Color(32, 34, 38), new java.awt.Color(52, 56, 64));

        javax.swing.JButton[] borrado = {btnBorrar, btnLimpiar};
        aplicarEfectoHover(borrado, new java.awt.Color(75, 35, 38), new java.awt.Color(110, 48, 52));

        javax.swing.JButton[] igual = {btnIgual};
        aplicarEfectoHover(igual, new java.awt.Color(0, 120, 215), new java.awt.Color(25, 145, 240));

        javax.swing.JButton[] barraSuperior = {lblUsuario, btnMenuHistorial, btnMenuGraficas};
        aplicarEfectoHover(barraSuperior, new java.awt.Color(22, 24, 28), new java.awt.Color(42, 46, 54));

        javax.swing.JButton[] botonSalir = {Salir};
        aplicarEfectoHover(botonSalir, new java.awt.Color(22, 24, 28), new java.awt.Color(110, 48, 52));
    }

    private void aplicarEfectoHover(javax.swing.JButton[] botones, java.awt.Color colorNormal, java.awt.Color colorHover) {
        for (javax.swing.JButton btn : botones) {
            btn.setBackground(colorNormal);
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(colorHover);
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(colorNormal);
                }
            });
        }
    }

    private void configurarSoporteSlotsLog() {
        Pantalla.addCaretListener(e -> {
            if (!actualizandoPantalla) {
                javax.swing.SwingUtilities.invokeLater(this::actualizarBrillosLog);
            }
        });

        Pantalla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int pos = Pantalla.getCaretPosition();
                for (SlotLog s : slotsLogActivos) {
                    if (pos >= s.idxLog + 2 && pos <= s.baseEnd) {
                        String bTxt = Pantalla.getText().substring(s.baseStart, s.baseEnd);
                        Pantalla.setCaretPosition(String.valueOf(SLOT_VACIO).equals(bTxt) ? s.baseStart : s.baseEnd);
                        break;
                    }
                    if (pos >= s.argStart && pos <= s.argEnd) {
                        String aTxt = Pantalla.getText().substring(s.argStart, s.argEnd);
                        if (String.valueOf(SLOT_VACIO).equals(aTxt)) {
                            Pantalla.setCaretPosition(s.argStart);
                        }
                        break;
                    }
                }
                actualizarBrillosLog();
            }
        });

        Pantalla.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent evt) {
                int pos = Pantalla.getCaretPosition();
                if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
                    for (SlotLog s : slotsLogActivos) {
                        String bTxt = Pantalla.getText().substring(s.baseStart, s.baseEnd);
                        if (pos == s.baseEnd || (String.valueOf(SLOT_VACIO).equals(bTxt) && pos == s.baseStart)) {
                            evt.consume();
                            Pantalla.setCaretPosition(s.argStart);
                            actualizarBrillosLog();
                            return;
                        }
                    }
                } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
                    for (SlotLog s : slotsLogActivos) {
                        if (pos == s.argStart) {
                            evt.consume();
                            String bTxt = Pantalla.getText().substring(s.baseStart, s.baseEnd);
                            Pantalla.setCaretPosition(String.valueOf(SLOT_VACIO).equals(bTxt) ? s.baseStart : s.baseEnd);
                            actualizarBrillosLog();
                            return;
                        }
                    }
                } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    evt.consume();
                    borrarCaracterInteligente();
                }
            }

            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (Character.isISOControl(c)) return;
                int pos = Pantalla.getCaretPosition();
                for (SlotLog s : slotsLogActivos) {
                    if ((pos >= s.baseStart && pos <= s.baseEnd) || (pos >= s.argStart && pos <= s.argEnd)) {
                        evt.consume();
                        escribirEnPantalla(String.valueOf(c));
                        return;
                    }
                }
            }
        });
    }

    private void escanearSlotsLog() {
        slotsLogActivos.clear();
        String txt = Pantalla.getText();
        int i = 0;
        while (i <= txt.length() - 3) {
            if (txt.startsWith("log", i)) {
                int p = i + 3;
                int baseStart = p;
                int baseEnd = p;

                if (p < txt.length() && txt.charAt(p) == SLOT_VACIO) {
                    baseStart = p;
                    baseEnd = p + 1;
                    p = baseEnd;
                } else if (p + 1 < txt.length() && txt.charAt(p) == '_' && txt.charAt(p + 1) == '(') {
                    int cierreBase = buscarParentesisCierre(txt, p + 1);
                    if (cierreBase != -1) {
                        baseStart = p + 2;
                        baseEnd = cierreBase;
                        p = cierreBase + 1;
                    }
                } else {
                    while (p < txt.length() && esSubindice(txt.charAt(p))) {
                        p++;
                    }
                    baseEnd = p;
                }

                if (baseEnd > baseStart && p < txt.length() && txt.charAt(p) == '(') {
                    int cierreArg = buscarParentesisCierre(txt, p);
                    if (cierreArg != -1) {
                        slotsLogActivos.add(new SlotLog(i, baseStart, baseEnd, p + 1, cierreArg));
                        i = cierreArg + 1;
                        continue;
                    }
                }
            }
            i++;
        }
    }

    private int buscarParentesisCierre(String txt, int posAbrir) {
        int nivel = 0;
        for (int k = posAbrir; k < txt.length(); k++) {
            char c = txt.charAt(k);
            if (c == '(') nivel++;
            else if (c == ')') {
                nivel--;
                if (nivel == 0) return k;
            }
        }
        return -1;
    }

    private void actualizarBrillosLog() {
        escanearSlotsLog();
        javax.swing.text.Highlighter hl = Pantalla.getHighlighter();
        hl.removeAllHighlights();

        int pos = Pantalla.getCaretPosition();
        for (SlotLog s : slotsLogActivos) {
            boolean baseActiva = (pos >= s.baseStart && pos <= s.baseEnd);
            boolean argActiva = !baseActiva && (pos >= s.argStart && pos <= s.argEnd);
            try {
                hl.addHighlight(s.baseStart, s.baseEnd, new PintorBrilloSlot(baseActiva));
                hl.addHighlight(s.argStart, s.argEnd, new PintorBrilloSlot(argActiva));
            } catch (javax.swing.text.BadLocationException ignored) {
            }
        }
        Pantalla.repaint();
    }

    private Character charASubindice(char c) {
        if (c >= '0' && c <= '9') {
            return (char) ('₀' + (c - '0'));
        }
        switch (c) {
            case 'a': return 'ₐ';
            case 'e': return 'ₑ';
            case 'i': return 'ᵢ';
            case 'x': return 'ₓ';
            case '+': return '₊';
            case '-': return '₋';
            default: return null;
        }
    }

    private char subindiceANormal(char c) {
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

    private boolean esSubindice(char c) {
        return (c >= '₀' && c <= '₉')
                || c == 'ₐ' || c == 'ₑ' || c == 'ᵢ' || c == 'ₓ'
                || c == '₊' || c == '₋';
    }

    private void escribirEnPantalla(String texto) {
        escanearSlotsLog();
        String actual = Pantalla.getText();
        int pos = Pantalla.getCaretPosition();

        for (SlotLog s : slotsLogActivos) {
            if (pos >= s.baseStart && pos <= s.baseEnd) {
                String baseActual = actual.substring(s.baseStart, s.baseEnd);
                boolean yaTieneParentesisBase = s.baseStart >= 2
                        && actual.charAt(s.baseStart - 2) == '_'
                        && actual.charAt(s.baseStart - 1) == '(';

                StringBuilder sub = new StringBuilder();
                boolean todosSub = true;
                for (int i = 0; i < texto.length(); i++) {
                    Character sc = charASubindice(texto.charAt(i));
                    if (sc != null) sub.append(sc);
                    else {
                        todosSub = false;
                        break;
                    }
                }

                actualizandoPantalla = true;
                try {
                    if (String.valueOf(SLOT_VACIO).equals(baseActual)) {
                        if (todosSub) {
                            String nuevo = actual.substring(0, s.baseStart) + sub + actual.substring(s.baseEnd);
                            Pantalla.setText(nuevo);
                            Pantalla.setCaretPosition(s.baseStart + sub.length());
                        } else {
                            String nuevo = actual.substring(0, s.baseStart) + "_(" + texto + ")" + actual.substring(s.baseEnd);
                            Pantalla.setText(nuevo);
                            Pantalla.setCaretPosition(s.baseStart + 2 + texto.length());
                        }
                    } else if (!yaTieneParentesisBase && todosSub) {
                        String nuevo = actual.substring(0, pos) + sub + actual.substring(pos);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(pos + sub.length());
                    } else if (!yaTieneParentesisBase) {
                        StringBuilder normal = new StringBuilder();
                        for (int i = 0; i < baseActual.length(); i++) {
                            normal.append(subindiceANormal(baseActual.charAt(i)));
                        }
                        int offsetRel = pos - s.baseStart;
                        normal.insert(offsetRel, texto);
                        String nuevo = actual.substring(0, s.baseStart) + "_(" + normal + ")" + actual.substring(s.baseEnd);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(s.baseStart + 2 + offsetRel + texto.length());
                    } else {
                        String nuevo = actual.substring(0, pos) + texto + actual.substring(pos);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(pos + texto.length());
                    }
                } finally {
                    actualizandoPantalla = false;
                }
                actualizarBrillosLog();
                return;
            }

            if (pos >= s.argStart && pos <= s.argEnd) {
                String argActual = actual.substring(s.argStart, s.argEnd);
                actualizandoPantalla = true;
                try {
                    if (String.valueOf(SLOT_VACIO).equals(argActual)) {
                        String nuevo = actual.substring(0, s.argStart) + texto + actual.substring(s.argEnd);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(s.argStart + texto.length());
                    } else {
                        String nuevo = actual.substring(0, pos) + texto + actual.substring(pos);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(pos + texto.length());
                    }
                } finally {
                    actualizandoPantalla = false;
                }
                actualizarBrillosLog();
                return;
            }
        }

        actualizandoPantalla = true;
        try {
            String nuevo = actual.substring(0, pos) + texto + actual.substring(pos);
            Pantalla.setText(nuevo);
            Pantalla.setCaretPosition(pos + texto.length());
        } finally {
            actualizandoPantalla = false;
        }
        actualizarBrillosLog();
    }

    private void borrarCaracterInteligente() {
        escanearSlotsLog();
        String actual = Pantalla.getText();
        if (actual.isEmpty()) return;
        int pos = Pantalla.getCaretPosition();

        for (SlotLog s : slotsLogActivos) {
            if (pos >= s.baseStart && pos <= s.baseEnd) {
                String baseActual = actual.substring(s.baseStart, s.baseEnd);
                actualizandoPantalla = true;
                try {
                    if (String.valueOf(SLOT_VACIO).equals(baseActual)) {
                        String nuevo = actual.substring(0, s.idxLog) + actual.substring(s.argEnd + 1);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(s.idxLog);
                    } else if (baseActual.length() == 1) {
                        boolean tienePar = s.baseStart >= 2 && actual.charAt(s.baseStart - 2) == '_';
                        int ini = tienePar ? s.baseStart - 2 : s.baseStart;
                        int fin = tienePar ? s.baseEnd + 1 : s.baseEnd;
                        String nuevo = actual.substring(0, ini) + SLOT_VACIO + actual.substring(fin);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(ini);
                    } else if (pos > s.baseStart) {
                        String nuevo = actual.substring(0, pos - 1) + actual.substring(pos);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(pos - 1);
                    }
                } finally {
                    actualizandoPantalla = false;
                }
                actualizarBrillosLog();
                return;
            }

            if (pos >= s.argStart && pos <= s.argEnd) {
                String argActual = actual.substring(s.argStart, s.argEnd);
                actualizandoPantalla = true;
                try {
                    if (String.valueOf(SLOT_VACIO).equals(argActual)) {
                        String bTxt = actual.substring(s.baseStart, s.baseEnd);
                        Pantalla.setCaretPosition(String.valueOf(SLOT_VACIO).equals(bTxt) ? s.baseStart : s.baseEnd);
                    } else if (argActual.length() == 1) {
                        String nuevo = actual.substring(0, s.argStart) + SLOT_VACIO + actual.substring(s.argEnd);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(s.argStart);
                    } else if (pos > s.argStart) {
                        String nuevo = actual.substring(0, pos - 1) + actual.substring(pos);
                        Pantalla.setText(nuevo);
                        Pantalla.setCaretPosition(pos - 1);
                    }
                } finally {
                    actualizandoPantalla = false;
                }
                actualizarBrillosLog();
                return;
            }
        }

        if (pos > 0) {
            actualizandoPantalla = true;
            try {
                String nuevo = actual.substring(0, pos - 1) + actual.substring(pos);
                Pantalla.setText(nuevo);
                Pantalla.setCaretPosition(pos - 1);
            } finally {
                actualizandoPantalla = false;
            }
            actualizarBrillosLog();
        }
    }

    private String normalizarLogsParaEvaluar(String expr) {
        String limpia = expr.replace("log" + SLOT_VACIO + "(", "log(");
        if (limpia.indexOf(SLOT_VACIO) != -1) {
            throw new IllegalArgumentException("Error: Completa el recuadro vacío del logaritmo");
        }
        return limpia;
    }

    private void configurarEventosBotones() {
        javax.swing.JButton[] numeros = {
            Num0, Num1, Num2, Num3, Num4, Num5, Num6, Num7, Num8, Num9
        };
        for (javax.swing.JButton btn : numeros) {
            btn.addActionListener(e -> escribirEnPantalla(btn.getText()));
        }

        javax.swing.JButton[] simbolos = {
            btnPunto, btnSuma, btnResta, btnMult, btnDiv, btnPotencia,
            btnParIzq, btnParDer, btnPi, btnEuler, btnImaginario,
            btnVarA, btnVarX, btnPorcentaje, btnRaiz
        };
        for (javax.swing.JButton btn : simbolos) {
            btn.addActionListener(e -> escribirEnPantalla(btn.getText()));
        }

        btnVarX.setToolTipText("Clic: insertar x | Clic derecho: asignar valor a x");
        btnVarA.setToolTipText("Clic: insertar a | Clic derecho: asignar valor a a");

        btnVarX.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (javax.swing.SwingUtilities.isRightMouseButton(evt)) {
                    pedirValorVariable('x');
                }
            }
        });

        btnVarA.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (javax.swing.SwingUtilities.isRightMouseButton(evt)) {
                    pedirValorVariable('a');
                }
            }
        });

        btnLog.setToolTipText("Inserta log con recuadros iluminados para base y argumento (haz clic en cada uno)");
        btnLog.addActionListener(e -> {
            String actual = Pantalla.getText();
            int pos = Pantalla.getCaretPosition();
            String plantilla = "log" + SLOT_VACIO + "(" + SLOT_VACIO + ")";
            actualizandoPantalla = true;
            try {
                Pantalla.setText(actual.substring(0, pos) + plantilla + actual.substring(pos));
                Pantalla.setCaretPosition(pos + 3);
            } finally {
                actualizandoPantalla = false;
            }
            actualizarBrillosLog();
            Pantalla.requestFocusInWindow();
        });

        btnLn.addActionListener(e -> escribirEnPantalla("ln("));
        btnSin.addActionListener(e -> escribirEnPantalla("sin("));
        btnCos.addActionListener(e -> escribirEnPantalla("cos("));
        btnTan.addActionListener(e -> escribirEnPantalla("tan("));
        btnAns.addActionListener(e -> escribirEnPantalla("Ans"));

        btnSigno.addActionListener(e -> {
            escanearSlotsLog();
            int pos = Pantalla.getCaretPosition();
            for (SlotLog s : slotsLogActivos) {
                if ((pos >= s.baseStart && pos <= s.baseEnd) || (pos >= s.argStart && pos <= s.argEnd)) {
                    escribirEnPantalla("-");
                    return;
                }
            }
            String actual = Pantalla.getText();
            if (actual.isEmpty()) {
                Pantalla.setText("-");
            } else if (actual.startsWith("-")) {
                Pantalla.setText(actual.substring(1));
            } else {
                Pantalla.setText("-" + actual);
            }
            actualizarBrillosLog();
        });

        btnBorrar.addActionListener(e -> borrarCaracterInteligente());

        btnLimpiar.addActionListener(e -> {
            Pantalla.setText("");
            actualizarBrillosLog();
        });

        btnIgual.addActionListener(e -> calcularResultado());
        Pantalla.addActionListener(e -> calcularResultado());
    }

    private void pedirValorVariable(char var) {
        double actual = (var == 'a') ? variableA : variableX;
        String entrada = javax.swing.JOptionPane.showInputDialog(
                this,
                "Valor actual de '" + var + "': " + actual + "\nIngresa el nuevo valor numérico para '" + var + "':",
                "Asignar variable " + var,
                javax.swing.JOptionPane.QUESTION_MESSAGE
        );
        if (entrada != null && !entrada.trim().isEmpty()) {
            try {
                double nuevoValor = Double.parseDouble(entrada.trim());
                if (var == 'a') {
                    variableA = nuevoValor;
                    aAsignadaManualmente = true;
                } else {
                    variableX = nuevoValor;
                    xAsignadaManualmente = true;
                }
            } catch (NumberFormatException ex) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Ingresa un número válido para '" + var + "'.",
                        "Valor inválido",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void calcularResultado() {
        String expresionOriginal = Pantalla.getText().trim();
        if (expresionOriginal.isEmpty()) {
            return;
        }

        try {
            String expresion = normalizarLogsParaEvaluar(expresionOriginal);

            if (procesarAsignacionVariable(expresion)) {
                actualizarBrillosLog();
                return;
            }

            boolean contieneX = expresion.matches(".*(?<![a-zA-Z])x(?![a-zA-Z]).*");
            boolean contieneA = expresion.matches(".*(?<![a-zA-Z])a(?![a-zA-Z]).*");

            if ((contieneX && !xAsignadaManualmente) || (contieneA && !aAsignadaManualmente)) {
                String resultadoAlgebraico =
                        modelo.EvaluadorMatematico.simplificarAlgebraico(expresion, ultimoAns);
                Pantalla.setText(resultadoAlgebraico);
                actualizarBrillosLog();

                Double valorNumericoBD = null;
                try {
                    double num = Double.parseDouble(resultadoAlgebraico);
                    ultimoAns = new modelo.EvaluadorMatematico.Complejo(num, 0);
                    valorNumericoBD = num;
                } catch (NumberFormatException ignored) {
                }

                guardarEnHistorialBD(expresion, valorNumericoBD, resultadoAlgebraico, "EXITO");
                return;
            }

            modelo.EvaluadorMatematico.Complejo resultado =
                    modelo.EvaluadorMatematico.evaluar(expresion, ultimoAns, variableA, variableX);

            String textoResultado = resultado.formatear();
            ultimoAns = resultado;

            Pantalla.setText(textoResultado);
            actualizarBrillosLog();

            Double valorNumericoBD = resultado.esReal() ? resultado.re : null;
            guardarEnHistorialBD(expresion, valorNumericoBD, textoResultado, "EXITO");

        } catch (Exception ex) {
            String mensajeError = (ex.getMessage() != null) ? ex.getMessage() : "Error de sintaxis";
            Pantalla.setText(mensajeError);
            actualizarBrillosLog();
            guardarEnHistorialBD(expresionOriginal, null, mensajeError, "ERROR");
        }
    }

    private boolean procesarAsignacionVariable(String expresion) {
        String sinEspacios = expresion.replaceAll("\\s+", "");
        if (sinEspacios.matches("(?i)^[ax]=.+$")) {
            char var = Character.toLowerCase(sinEspacios.charAt(0));
            String exprValor = sinEspacios.substring(2);
            modelo.EvaluadorMatematico.Complejo val =
                    modelo.EvaluadorMatematico.evaluar(exprValor, ultimoAns, variableA, variableX);
            if (!val.esReal()) {
                throw new IllegalArgumentException("La variable '" + var + "' debe ser un número real");
            }
            if (var == 'a') {
                variableA = val.re;
                aAsignadaManualmente = true;
            } else {
                variableX = val.re;
                xAsignadaManualmente = true;
            }
            ultimoAns = val;
            Pantalla.setText(var + " = " + val.formatear());
            return true;
        }
        return false;
    }

    private void cargarVariablesDesdeBD() {
        try {
            modelo.AdminSimbolos_variablesDB adminSim = new modelo.AdminSimbolos_variablesDB();
            for (Object obj : adminSim.listarTodo()) {
                modelo.Simbolos_variables sim = (modelo.Simbolos_variables) obj;
                if ("a".equalsIgnoreCase(sim.getIdentificador()) && !aAsignadaManualmente) {
                    variableA = sim.getValor_numerico();
                } else if ("x".equalsIgnoreCase(sim.getIdentificador()) && !xAsignadaManualmente) {
                    variableX = sim.getValor_numerico();
                }
            }
            if (!xAsignadaManualmente && variableX == variableA) {
                variableX = (variableA == 2.0) ? 3.0 : 2.0;
            }
        } catch (Exception e) {
        }
    }

    private void guardarEnHistorialBD(String expresion, Double resultadoNum, String resultadoFormateado, String estado) {
        try {
            modelo.Historial_calculos registro = new modelo.Historial_calculos();
            registro.setExpresion_completa(expresion);
            registro.setResultado_numerico(resultadoNum);
            registro.setResultado_formateado(resultadoFormateado);
            registro.setEstado(estado);
            registro.setId_usuario(idUsuarioActivo);

            modelo.AdminHistorial_calculosDB adminHist = new modelo.AdminHistorial_calculosDB();
            adminHist.insertar(registro);
        } catch (Exception e) {
            System.out.println("Aviso: No se pudo guardar en historial_calculos (" + e.getMessage() + ")");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        panelTeclado = new javax.swing.JPanel();
        btnSin = new javax.swing.JButton();
        btnCos = new javax.swing.JButton();
        btnTan = new javax.swing.JButton();
        btnBorrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        Num1 = new javax.swing.JButton();
        Num2 = new javax.swing.JButton();
        Num3 = new javax.swing.JButton();
        btnRaiz = new javax.swing.JButton();
        btnPotencia = new javax.swing.JButton();
        Num4 = new javax.swing.JButton();
        Num5 = new javax.swing.JButton();
        Num6 = new javax.swing.JButton();
        btnLog = new javax.swing.JButton();
        btnLn = new javax.swing.JButton();
        Num7 = new javax.swing.JButton();
        Num8 = new javax.swing.JButton();
        Num9 = new javax.swing.JButton();
        btnMult = new javax.swing.JButton();
        btnDiv = new javax.swing.JButton();
        btnPi = new javax.swing.JButton();
        Num0 = new javax.swing.JButton();
        btnPunto = new javax.swing.JButton();
        btnSuma = new javax.swing.JButton();
        btnResta = new javax.swing.JButton();
        btnImaginario = new javax.swing.JButton();
        btnEuler = new javax.swing.JButton();
        btnParIzq = new javax.swing.JButton();
        btnParDer = new javax.swing.JButton();
        btnIgual = new javax.swing.JButton();
        btnVarX = new javax.swing.JButton();
        btnVarA = new javax.swing.JButton();
        btnAns = new javax.swing.JButton();
        btnPorcentaje = new javax.swing.JButton();
        btnSigno = new javax.swing.JButton();
        Pantalla = new javax.swing.JTextField();
        panelSuperior = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        lblUsuario = new javax.swing.JButton();
        btnMenuHistorial = new javax.swing.JButton();
        btnMenuGraficas = new javax.swing.JButton();
        Salir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        panelTeclado.setBackground(new java.awt.Color(0, 0, 0));
        panelTeclado.setForeground(new java.awt.Color(51, 51, 51));
        panelTeclado.setLayout(new java.awt.GridLayout(0, 5, 6, 6));

        btnSin.setBackground(new java.awt.Color(32, 34, 38));
        btnSin.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSin.setForeground(new java.awt.Color(210, 215, 225));
        btnSin.setText("sin");
        btnSin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnSin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSin.setFocusPainted(false);
        btnSin.addActionListener(this::btnSinActionPerformed);
        panelTeclado.add(btnSin);

        btnCos.setBackground(new java.awt.Color(32, 34, 38));
        btnCos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCos.setForeground(new java.awt.Color(210, 215, 225));
        btnCos.setText("cos");
        btnCos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnCos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCos.setFocusPainted(false);
        panelTeclado.add(btnCos);

        btnTan.setBackground(new java.awt.Color(32, 34, 38));
        btnTan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTan.setForeground(new java.awt.Color(210, 215, 225));
        btnTan.setText("tan");
        btnTan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnTan.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnTan.setFocusPainted(false);
        panelTeclado.add(btnTan);

        btnBorrar.setBackground(new java.awt.Color(75, 35, 38));
        btnBorrar.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnBorrar.setForeground(new java.awt.Color(255, 120, 120));
        btnBorrar.setText("⌫");
        btnBorrar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnBorrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBorrar.setFocusPainted(false);
        btnBorrar.addActionListener(this::btnBorrarActionPerformed);
        panelTeclado.add(btnBorrar);

        btnLimpiar.setBackground(new java.awt.Color(75, 35, 38));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 120, 120));
        btnLimpiar.setText("C");
        btnLimpiar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiar.setFocusPainted(false);
        panelTeclado.add(btnLimpiar);

        Num1.setBackground(new java.awt.Color(45, 45, 50));
        Num1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num1.setForeground(new java.awt.Color(255, 255, 255));
        Num1.setText("1");
        Num1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num1.setFocusPainted(false);
        panelTeclado.add(Num1);

        Num2.setBackground(new java.awt.Color(45, 45, 50));
        Num2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num2.setForeground(new java.awt.Color(255, 255, 255));
        Num2.setText("2");
        Num2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num2.setFocusPainted(false);
        panelTeclado.add(Num2);

        Num3.setBackground(new java.awt.Color(45, 45, 50));
        Num3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num3.setForeground(new java.awt.Color(255, 255, 255));
        Num3.setText("3");
        Num3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num3.setFocusPainted(false);
        panelTeclado.add(Num3);

        btnRaiz.setBackground(new java.awt.Color(32, 34, 38));
        btnRaiz.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRaiz.setForeground(new java.awt.Color(210, 215, 225));
        btnRaiz.setText("√");
        btnRaiz.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnRaiz.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRaiz.setFocusPainted(false);
        panelTeclado.add(btnRaiz);

        btnPotencia.setBackground(new java.awt.Color(32, 34, 38));
        btnPotencia.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPotencia.setForeground(new java.awt.Color(210, 215, 225));
        btnPotencia.setText("^");
        btnPotencia.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnPotencia.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPotencia.setFocusPainted(false);
        panelTeclado.add(btnPotencia);

        Num4.setBackground(new java.awt.Color(45, 45, 50));
        Num4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num4.setForeground(new java.awt.Color(255, 255, 255));
        Num4.setText("4");
        Num4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num4.setFocusPainted(false);
        panelTeclado.add(Num4);

        Num5.setBackground(new java.awt.Color(45, 45, 50));
        Num5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num5.setForeground(new java.awt.Color(255, 255, 255));
        Num5.setText("5");
        Num5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num5.setFocusPainted(false);
        panelTeclado.add(Num5);

        Num6.setBackground(new java.awt.Color(45, 45, 50));
        Num6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num6.setForeground(new java.awt.Color(255, 255, 255));
        Num6.setText("6");
        Num6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num6.setFocusPainted(false);
        panelTeclado.add(Num6);

        btnLog.setBackground(new java.awt.Color(32, 34, 38));
        btnLog.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLog.setForeground(new java.awt.Color(210, 215, 225));
        btnLog.setText("log");
        btnLog.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnLog.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLog.setFocusPainted(false);
        panelTeclado.add(btnLog);

        btnLn.setBackground(new java.awt.Color(32, 34, 38));
        btnLn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLn.setForeground(new java.awt.Color(210, 215, 225));
        btnLn.setText("ln");
        btnLn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnLn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLn.setFocusPainted(false);
        panelTeclado.add(btnLn);

        Num7.setBackground(new java.awt.Color(45, 45, 50));
        Num7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num7.setForeground(new java.awt.Color(255, 255, 255));
        Num7.setText("7");
        Num7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num7.setFocusPainted(false);
        panelTeclado.add(Num7);

        Num8.setBackground(new java.awt.Color(45, 45, 50));
        Num8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num8.setForeground(new java.awt.Color(255, 255, 255));
        Num8.setText("8");
        Num8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num8.setFocusPainted(false);
        panelTeclado.add(Num8);

        Num9.setBackground(new java.awt.Color(45, 45, 50));
        Num9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num9.setForeground(new java.awt.Color(255, 255, 255));
        Num9.setText("9");
        Num9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num9.setFocusPainted(false);
        panelTeclado.add(Num9);

        btnMult.setBackground(new java.awt.Color(32, 34, 38));
        btnMult.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMult.setForeground(new java.awt.Color(210, 215, 225));
        btnMult.setText("*");
        btnMult.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnMult.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMult.setFocusPainted(false);
        panelTeclado.add(btnMult);

        btnDiv.setBackground(new java.awt.Color(32, 34, 38));
        btnDiv.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDiv.setForeground(new java.awt.Color(210, 215, 225));
        btnDiv.setText("/");
        btnDiv.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnDiv.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDiv.setFocusPainted(false);
        panelTeclado.add(btnDiv);

        btnPi.setBackground(new java.awt.Color(32, 34, 38));
        btnPi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPi.setForeground(new java.awt.Color(100, 210, 255));
        btnPi.setText("π");
        btnPi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnPi.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPi.setFocusPainted(false);
        panelTeclado.add(btnPi);

        Num0.setBackground(new java.awt.Color(45, 45, 50));
        Num0.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Num0.setForeground(new java.awt.Color(255, 255, 255));
        Num0.setText("0");
        Num0.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        Num0.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Num0.setFocusPainted(false);
        panelTeclado.add(Num0);

        btnPunto.setBackground(new java.awt.Color(32, 34, 38));
        btnPunto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPunto.setForeground(new java.awt.Color(100, 210, 255));
        btnPunto.setText(".");
        btnPunto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnPunto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPunto.setFocusPainted(false);
        panelTeclado.add(btnPunto);

        btnSuma.setBackground(new java.awt.Color(32, 34, 38));
        btnSuma.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSuma.setForeground(new java.awt.Color(210, 215, 225));
        btnSuma.setText("+");
        btnSuma.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnSuma.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSuma.setFocusPainted(false);
        panelTeclado.add(btnSuma);

        btnResta.setBackground(new java.awt.Color(32, 34, 38));
        btnResta.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnResta.setForeground(new java.awt.Color(210, 215, 225));
        btnResta.setText("-");
        btnResta.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnResta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnResta.setFocusPainted(false);
        panelTeclado.add(btnResta);

        btnImaginario.setBackground(new java.awt.Color(32, 34, 38));
        btnImaginario.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnImaginario.setForeground(new java.awt.Color(100, 210, 255));
        btnImaginario.setText("i");
        btnImaginario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnImaginario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnImaginario.setFocusPainted(false);
        panelTeclado.add(btnImaginario);

        btnEuler.setBackground(new java.awt.Color(32, 34, 38));
        btnEuler.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEuler.setForeground(new java.awt.Color(100, 210, 255));
        btnEuler.setText("e");
        btnEuler.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnEuler.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEuler.setFocusPainted(false);
        panelTeclado.add(btnEuler);

        btnParIzq.setBackground(new java.awt.Color(32, 34, 38));
        btnParIzq.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnParIzq.setForeground(new java.awt.Color(100, 210, 255));
        btnParIzq.setText("(");
        btnParIzq.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnParIzq.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnParIzq.setFocusPainted(false);
        panelTeclado.add(btnParIzq);

        btnParDer.setBackground(new java.awt.Color(32, 34, 38));
        btnParDer.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnParDer.setForeground(new java.awt.Color(100, 210, 255));
        btnParDer.setText(")");
        btnParDer.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnParDer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnParDer.setFocusPainted(false);
        panelTeclado.add(btnParDer);

        btnIgual.setBackground(new java.awt.Color(0, 120, 215));
        btnIgual.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnIgual.setForeground(new java.awt.Color(255, 255, 255));
        btnIgual.setText("=");
        btnIgual.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));
        btnIgual.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnIgual.setFocusPainted(false);
        panelTeclado.add(btnIgual);

        btnVarX.setBackground(new java.awt.Color(32, 34, 38));
        btnVarX.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnVarX.setForeground(new java.awt.Color(210, 215, 225));
        btnVarX.setText("x");
        panelTeclado.add(btnVarX);

        btnVarA.setBackground(new java.awt.Color(32, 34, 38));
        btnVarA.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnVarA.setForeground(new java.awt.Color(210, 215, 225));
        btnVarA.setText("a");
        panelTeclado.add(btnVarA);

        btnAns.setBackground(new java.awt.Color(32, 34, 38));
        btnAns.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAns.setForeground(new java.awt.Color(210, 215, 225));
        btnAns.setText("Ans");
        panelTeclado.add(btnAns);

        btnPorcentaje.setBackground(new java.awt.Color(32, 34, 38));
        btnPorcentaje.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPorcentaje.setForeground(new java.awt.Color(210, 215, 225));
        btnPorcentaje.setText("%");
        panelTeclado.add(btnPorcentaje);

        btnSigno.setBackground(new java.awt.Color(32, 34, 38));
        btnSigno.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSigno.setForeground(new java.awt.Color(210, 215, 225));
        btnSigno.setText("+/-");
        panelTeclado.add(btnSigno);

        Pantalla.setBackground(new java.awt.Color(22, 24, 28));
        Pantalla.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        Pantalla.setForeground(new java.awt.Color(255, 255, 255));
        Pantalla.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        Pantalla.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(62, 62, 68)));

        panelSuperior.setBackground(new java.awt.Color(24, 26, 30));
        panelSuperior.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(62, 62, 68)));
        panelSuperior.setForeground(new java.awt.Color(255, 255, 255));
        panelSuperior.setToolTipText("");

        jComboBox1.setBackground(new java.awt.Color(22, 24, 28));
        jComboBox1.setFont(new java.awt.Font("Segoe UI Symbol", 1, 12)); // NOI18N
        jComboBox1.setForeground(new java.awt.Color(230, 230, 235));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "usuarios" }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        lblUsuario.setBackground(new java.awt.Color(22, 24, 28));
        lblUsuario.setFont(new java.awt.Font("Segoe UI Symbol", 1, 12)); // NOI18N
        lblUsuario.setForeground(new java.awt.Color(230, 230, 235));
        lblUsuario.setText("Administrar usuarios ▾");
        lblUsuario.addActionListener(this::lblUsuarioActionPerformed);

        btnMenuHistorial.setBackground(new java.awt.Color(22, 24, 28));
        btnMenuHistorial.setFont(new java.awt.Font("Segoe UI Symbol", 1, 12)); // NOI18N
        btnMenuHistorial.setForeground(new java.awt.Color(230, 230, 235));
        btnMenuHistorial.setText("Historial ▾");

        btnMenuGraficas.setBackground(new java.awt.Color(22, 24, 28));
        btnMenuGraficas.setFont(new java.awt.Font("Segoe UI Symbol", 1, 12)); // NOI18N
        btnMenuGraficas.setForeground(new java.awt.Color(230, 230, 235));
        btnMenuGraficas.setText("Gráficas ▾");
        btnMenuGraficas.addActionListener(this::btnMenuGraficasActionPerformed);

        Salir.setBackground(new java.awt.Color(22, 24, 28));
        Salir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Salir.setForeground(new java.awt.Color(230, 230, 235));
        Salir.setText("Salir");
        Salir.addActionListener(this::SalirActionPerformed);

        javax.swing.GroupLayout panelSuperiorLayout = new javax.swing.GroupLayout(panelSuperior);
        panelSuperior.setLayout(panelSuperiorLayout);
        panelSuperiorLayout.setHorizontalGroup(
            panelSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSuperiorLayout.createSequentialGroup()
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMenuHistorial)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMenuGraficas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Salir)
                .addGap(14, 14, 14))
        );
        panelSuperiorLayout.setVerticalGroup(
            panelSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblUsuario)
                .addComponent(btnMenuHistorial)
                .addComponent(btnMenuGraficas)
                .addComponent(Salir))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelSuperior, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelTeclado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(Pantalla, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(panelSuperior, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
                .addComponent(Pantalla, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(panelTeclado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSinActionPerformed

    private void btnBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBorrarActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void lblUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lblUsuarioActionPerformed
    FrmDiagAdministrarUsuario dialog = new FrmDiagAdministrarUsuario(this, true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);
    this.cargarUsuariosEnCombo();
    }//GEN-LAST:event_lblUsuarioActionPerformed

    private void btnMenuGraficasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuGraficasActionPerformed
        cargarVariablesDesdeBD();
        String exprActual = Pantalla.getText().trim().replace("log" + SLOT_VACIO + "(", "log(");
        String funcionInicial = exprActual.contains("x") ? exprActual : "sin(x)";

        FrmDiagGraficas dialog = new FrmDiagGraficas(this, true, funcionInicial, variableA, ultimoAns);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }//GEN-LAST:event_btnMenuGraficasActionPerformed

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_SalirActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmMain().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Num0;
    private javax.swing.JButton Num1;
    private javax.swing.JButton Num2;
    private javax.swing.JButton Num3;
    private javax.swing.JButton Num4;
    private javax.swing.JButton Num5;
    private javax.swing.JButton Num6;
    private javax.swing.JButton Num7;
    private javax.swing.JButton Num8;
    private javax.swing.JButton Num9;
    private javax.swing.JTextField Pantalla;
    private javax.swing.JButton Salir;
    private javax.swing.JButton btnAns;
    private javax.swing.JButton btnBorrar;
    private javax.swing.JButton btnCos;
    private javax.swing.JButton btnDiv;
    private javax.swing.JButton btnEuler;
    private javax.swing.JButton btnIgual;
    private javax.swing.JButton btnImaginario;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnLn;
    private javax.swing.JButton btnLog;
    private javax.swing.JButton btnMenuGraficas;
    private javax.swing.JButton btnMenuHistorial;
    private javax.swing.JButton btnMult;
    private javax.swing.JButton btnParDer;
    private javax.swing.JButton btnParIzq;
    private javax.swing.JButton btnPi;
    private javax.swing.JButton btnPorcentaje;
    private javax.swing.JButton btnPotencia;
    private javax.swing.JButton btnPunto;
    private javax.swing.JButton btnRaiz;
    private javax.swing.JButton btnResta;
    private javax.swing.JButton btnSigno;
    private javax.swing.JButton btnSin;
    private javax.swing.JButton btnSuma;
    private javax.swing.JButton btnTan;
    private javax.swing.JButton btnVarA;
    private javax.swing.JButton btnVarX;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton lblUsuario;
    private javax.swing.JPanel panelSuperior;
    private javax.swing.JPanel panelTeclado;
    // End of variables declaration//GEN-END:variables
}