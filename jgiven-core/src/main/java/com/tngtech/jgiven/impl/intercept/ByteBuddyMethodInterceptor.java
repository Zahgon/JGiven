package com.tngtech.jgiven.impl.intercept;

import com.tngtech.jgiven.impl.ByteBuddyStageClassCreator.StepInterceptorGetterSetter;
import net.bytebuddy.implementation.bind.annotation.AllArguments;
import net.bytebuddy.implementation.bind.annotation.BindingPriority;
import net.bytebuddy.implementation.bind.annotation.DefaultCall;
import net.bytebuddy.implementation.bind.annotation.FieldProxy;
import net.bytebuddy.implementation.bind.annotation.Origin;
import net.bytebuddy.implementation.bind.annotation.RuntimeType;
import net.bytebuddy.implementation.bind.annotation.SuperCall;
import net.bytebuddy.implementation.bind.annotation.This;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import static com.tngtech.jgiven.impl.ByteBuddyStageClassCreator.INTERCEPTOR_FIELD_NAME;

/**
 * StepInterceptorImpl that uses ByteBuddy Method interceptor with annotations for intercepting JGiven methods
 */
public class ByteBuddyMethodInterceptor {

    @RuntimeType
    @BindingPriority(BindingPriority.DEFAULT * 3)
    public Object interceptSuper(@SuperCall final Callable<?> zuper, @This final Object receiver, @Origin Method method, @AllArguments final Object[] parameters, @FieldProxy(INTERCEPTOR_FIELD_NAME) StepInterceptorGetterSetter stepInterceptorGetter) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RuntimeType
    @BindingPriority(BindingPriority.DEFAULT * 2)
    public Object interceptDefault(@DefaultCall final Callable<?> zuper, @This final Object receiver, @Origin Method method, @AllArguments final Object[] parameters, @FieldProxy(INTERCEPTOR_FIELD_NAME) StepInterceptorGetterSetter stepInterceptorGetter) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RuntimeType
    public Object intercept(@This final Object receiver, @Origin final Method method, @AllArguments final Object[] parameters, @FieldProxy(INTERCEPTOR_FIELD_NAME) StepInterceptorGetterSetter stepInterceptorGetter) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
