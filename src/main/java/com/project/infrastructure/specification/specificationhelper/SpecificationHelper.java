package com.project.infrastructure.specification.specificationhelper;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Path;

import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public final class SpecificationHelper {
    private SpecificationHelper() {

    }


    private static <T> Path<?> getPath(final Root<T> root, final String... fields) {
        Path<?> path = root;

        for (String st : fields) {
            path = path.get(st);
        }

        return path;
    }

    public static <V extends Comparable<? super V>> Predicate buildRangePredicate(Path<V> path,
                                                                                 CriteriaBuilder cb,
                                                                                 V min,
                                                                                 V max
                                                                                 ) {
        if (min == null && max == null) {
            return null;
        }
        if (min == null) {
            return cb.lessThanOrEqualTo(path, max);
        }
        if (max == null) {
            return cb.greaterThanOrEqualTo(path, min);
        }
        return cb.between(path, min, max);
    }

    private static <V> Predicate buildEqualPredicate(Path<?> path,
                                                    CriteriaBuilder cb,
                                                    V value) {
        return value == null
                ? null
                : cb.equal(path, value);
    }

    private static Predicate buildLikePredicate(Path<String> path,
                                                   CriteriaBuilder cb,
                                                   String value) {
        String pattern = "%" + value + "%";

        return value == null
                ? null
                : cb.like(path, pattern);
    }


    private static <V extends Comparable<? super V>> Predicate buildGreaterThanOrEqualPredicate(Path<V> path,
                                                    CriteriaBuilder cb,
                                                    V value) {
        return value == null
                ? null
                : cb.greaterThanOrEqualTo(path, value);
    }

    private static <V extends Comparable<? super V>> Predicate buildLesserThanOrEqualPredicate(Path<V> path,
                                                                                               CriteriaBuilder cb,
                                                                                               V value) {
        return value == null
                ? null
                : cb.lessThanOrEqualTo(path, value);
    }

    public static <T, V> Specification<T> equal(final V value, final String... fields) {

        return ((root, query, cb) -> {
            Path<T> path = (Path<T>) getPath(root, fields);

            return buildEqualPredicate(path, cb, value);
        });



    }

    public static <T> Specification<T> like(final String value, final String... fields) {
        return ((root, query, cb) -> {
            Path<String> path = (Path<String>) getPath(root, fields);
            return buildLikePredicate(path, cb, value);
        });
    }

    public static <E, V extends Comparable<? super V>> Specification<E> range(final V min,
                                                                           final V max,
                                                                           final String... fields) {
        return ((root, query, cb) -> {
           Path<V> path = (Path<V>) getPath(root, fields);
           return buildRangePredicate(path, cb, min, max);
        });

    }

    public static <E,V extends Comparable<? super V>> Specification<E> greaterThanEqual(final V value,
                                                                                      final String... fields) {
        return ((root, query, cb) -> {
            Path<V> path = (Path<V>) getPath(root, fields);

            return buildGreaterThanOrEqualPredicate(path, cb, value);
        });

    }

    public static <E,V extends Comparable<? super V>> Specification<E> lesserThanEqual(final V value, final String... fields) {
        return ((root, query, cb) -> {
            Path<V> path = (Path<V>) getPath(root, fields);

            return buildLesserThanOrEqualPredicate(path, cb, value);
        });
    }



}
