void main() {
    Queue<Integer> stack = new Queue<Integer>(4);

    System.out.println(stack.IsEmpty());
    stack.add(1);
    stack.add(2);
    stack.add(3);
    System.out.println(stack.size());
    stack.add(4);
    System.out.println(stack.size());
    stack.offer(5);
    System.out.println(stack.ShrinkIsNeeded());
    stack.offer(6);
    stack.add(7);
    stack.offer(8);
    stack.remove();
    System.out.println(stack.IsEmpty());
    stack.offer(100);
    System.out.println(stack.ShrinkIsNeeded());
    System.out.println(stack.poll());
    System.out.println(stack.toString());
    stack.clear();
    System.out.println(stack.size());
    System.out.println(stack.IsEmpty());

}

