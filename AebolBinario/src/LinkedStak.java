public class LinkedStak<E> implements Interfaz<E> {

        private Nodo<E> top;

        public LinkedStak() {
            this.top = null;
        }

        @Override
        public boolean isEmpty() {
            return top == null;
        }

        @Override
        public void Push(E item) {

            Nodo<E> n = new Nodo<>(item);

            if (isEmpty()) {
                top = n;
            } else {
                n.setNext(top);
                top = n;
            }
        }

        @Override
        public E Top() {
            if (isEmpty()) {
                return null;
            } else {
                return top.getInfo();
            }
        }

        @Override
        public E Pop() {
            if (isEmpty()) {
                return null;
            } else {
                E aux = top.getInfo();
                top = top.getNext();
                return aux;
            }
        }
    }




