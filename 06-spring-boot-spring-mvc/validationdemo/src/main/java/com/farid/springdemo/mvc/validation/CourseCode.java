package com.farid.springdemo.mvc.validation;


@Constraint(validatedBy = CourseCodeConstraintValidator.class)
@Target(ElementType.METHOD, ElementType.FIELD)
@Renetion(RenetionPolicy.RUNTIME)
public @interface CourseCode {

    public String value() default "LUV";

    public String message() default "must start with LUV";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};

}