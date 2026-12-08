    package poo2526g43.presentation.menus;

    import lombok.Getter;
    import lombok.NonNull;
    import lombok.Setter;

    import java.util.function.BooleanSupplier;

    public class MenuItem
    {
        private static final BooleanSupplier TRUTH = () -> true;
        private static final Runnable        NOP   = () -> {return;};

        //_______________________________________________________________________________________________
        // INSTANCE FIELDS
        //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

        @NonNull @Getter @Setter
        private String label = "Foo";

        @NonNull
        private BooleanSupplier precondition = TRUTH;

        @NonNull
        private Runnable handler = NOP;

        //_______________________________________________________________________________________________
        // CONSTRUCTORS
        //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

        public MenuItem(@NonNull String label,
                        @NonNull Runnable handler,
                        @NonNull BooleanSupplier precondition)
        {
            this.label        = label;
            this.precondition = precondition;
            this.handler      = handler;
        }

        public MenuItem(@NonNull String label,
                        @NonNull Runnable handler)
        {
            this(label, handler, TRUTH);
        }

        public MenuItem(@NonNull String label)
        {
            this(label, NOP, TRUTH);
        }

        //_______________________________________________________________________________________________
        // LOGIC
        //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

        public boolean isSelectable()
        {
            return precondition.getAsBoolean();
        }

        public void handle()
        {
            if (this.isSelectable()) handler.run();
        }

        //_______________________________________________________________________________________________
        // OBJECT OVERRIDES
        //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

        @Override
        public String toString()
        {
            return this.isSelectable() ? label : "-";
        }
    }
