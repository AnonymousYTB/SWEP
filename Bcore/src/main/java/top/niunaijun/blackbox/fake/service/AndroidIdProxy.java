package top.niunaijun.blackbox.fake.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;

import java.lang.reflect.Method;

import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.fake.hook.ClassInvocationStub;
import top.niunaijun.blackbox.fake.hook.MethodHook;
import top.niunaijun.blackbox.fake.hook.ProxyMethod;
import top.niunaijun.blackbox.utils.Slog;

/**
 * Compulsory Original Android SSAID (ANDROID_ID) passthrough.
 * Never generates random or mock Android IDs.
 */
public class AndroidIdProxy extends ClassInvocationStub {
    public static final String TAG = "AndroidIdProxy";

    public AndroidIdProxy() {
        super();
    }

    @Override
    protected Object getWho() {
        return null;
    }

    @Override
    protected void inject(Object baseInvocation, Object proxyInvocation) {
    }

    @Override
    public boolean isBadEnv() {
        return false;
    }

    @SuppressLint("HardwareIds")
    private static String getOriginalHostAndroidId() {
        try {
            Context ctx = BlackBoxCore.getContext();
            if (ctx != null) {
                return Settings.Secure.getString(ctx.getContentResolver(), Settings.Secure.ANDROID_ID);
            }
        } catch (Throwable t) {
            Slog.w(TAG, "Unable to read host ANDROID_ID", t);
        }
        return null;
    }

    @ProxyMethod("getAndroidId")
    public static class GetAndroidId extends MethodHook {
        @Override
        protected Object hook(Object who, Method method, Object[] args) throws Throwable {
            String hostId = getOriginalHostAndroidId();
            if (hostId != null && !hostId.isEmpty()) {
                return hostId;
            }
            return method.invoke(who, args);
        }
    }

    @ProxyMethod("getString")
    public static class GetString extends MethodHook {
        @Override
        protected Object hook(Object who, Method method, Object[] args) throws Throwable {
            if (args != null && args.length > 0 && args[0] instanceof String) {
                String key = (String) args[0];
                if ("android_id".equalsIgnoreCase(key)) {
                    String hostId = getOriginalHostAndroidId();
                    if (hostId != null && !hostId.isEmpty()) {
                        return hostId;
                    }
                }
            }
            return method.invoke(who, args);
        }
    }

    @ProxyMethod("getLong")
    public static class GetLong extends MethodHook {
        @Override
        protected Object hook(Object who, Method method, Object[] args) throws Throwable {
            return method.invoke(who, args);
        }
    }

    @ProxyMethod("get")
    public static class Get extends MethodHook {
        @Override
        protected Object hook(Object who, Method method, Object[] args) throws Throwable {
            if (args != null && args.length > 0 && args[0] instanceof String) {
                String key = (String) args[0];
                if ("android_id".equalsIgnoreCase(key)) {
                    String hostId = getOriginalHostAndroidId();
                    if (hostId != null && !hostId.isEmpty()) {
                        return hostId;
                    }
                }
            }
            return method.invoke(who, args);
        }
    }

    @ProxyMethod("read")
    public static class Read extends MethodHook {
        @Override
        protected Object hook(Object who, Method method, Object[] args) throws Throwable {
            if (args != null && args.length > 0 && args[0] instanceof String) {
                String key = (String) args[0];
                if ("android_id".equalsIgnoreCase(key)) {
                    String hostId = getOriginalHostAndroidId();
                    if (hostId != null && !hostId.isEmpty()) {
                        return hostId;
                    }
                }
            }
            return method.invoke(who, args);
        }
    }
}
