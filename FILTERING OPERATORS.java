<<<<<<< HEAD
Flux<Integer> numbers = Flux.just(1,2,3,4,5);
Flux<Integer> evens = numbers.filter(n -> n%2==0);
evens.subscribe(System.out::println); // 2,4
=======
Flux<Integer> numbers = Flux.just(1,2,3,4,5);
Flux<Integer> evens = numbers.filter(n -> n%2==0);
evens.subscribe(System.out::println); // 2,4
>>>>>>> 031d4b6181fe84d20ba6e45ad8ad12c2df24ef71
