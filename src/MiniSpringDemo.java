import service.UserService;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;

public class MiniSpringDemo {

	public static void main(String[] args) throws NoSuchMethodException, ClassNotFoundException, InvocationTargetException, InstantiationException, IllegalAccessException {
		Class<?> aClass = Class.forName("service.impl.UserServiceImpl");
		UserService instance = (UserService) aClass.getDeclaredConstructor().newInstance();
		instance.sayHello("反射");

		System.out.println("--- 分割线 ---"); // 加个分割线，方便看输出

		UserService proxyInstance = (UserService) Proxy.newProxyInstance(aClass.getClassLoader(), aClass.getInterfaces(),
		(proxy, method, args1) -> {
					System.out.println(">>> AOP 前置增强...");
					Object result = method.invoke(instance, args1);
					System.out.println("<<< AOP 后置增强...");
					return result;
				});

		proxyInstance.sayHello("代理");
	}
}
