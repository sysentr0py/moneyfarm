package com.moneyfarm.core.facilities.featureproviding;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: FeatureProviders.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/FeatureProviders;", "", "<init>", "()V", "reset", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FeatureProviders {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<IFeatureProvider> mProviders = new ArrayList();

    /* compiled from: FeatureProviders.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ-\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0012¢\u0006\u0002\u0010\u0013J$\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\n\b\u0000\u0010\u0010\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0086\b¢\u0006\u0002\u0010\u0014J-\u0010\u0015\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0012¢\u0006\u0002\u0010\u0013J$\u0010\u0015\u001a\u0004\u0018\u0001H\u0010\"\n\b\u0000\u0010\u0010\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0086\b¢\u0006\u0002\u0010\u0014JP\u0010\u0016\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u0001H\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0019\u0018\u00010\u0017\"\b\b\u0000\u0010\u0018*\u00020\u0001\"\b\b\u0001\u0010\u0019*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0012J;\u0010\u0016\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u0001H\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0019\u0018\u00010\u0017\"\n\b\u0000\u0010\u0018\u0018\u0001*\u00020\u0001\"\n\b\u0001\u0010\u0019\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0086\bJ\u001c\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0 J(\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0 J\u0006\u0010&\u001a\u00020\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/core/facilities/featureproviding/FeatureProviders$Companion;", "", "<init>", "()V", "mProviders", "", "Lcom/moneyfarm/core/facilities/featureproviding/IFeatureProvider;", "clear", "", "add", "tracker", Constants.ENABLE_DISABLE, "", "feature", "Lcom/moneyfarm/core/facilities/featureproviding/Feature;", "getBehaviourConfigOrNull", ExifInterface.GPS_DIRECTION_TRUE, "kClass", "Lkotlin/reflect/KClass;", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature;Lkotlin/reflect/KClass;)Ljava/lang/Object;", "(Lcom/moneyfarm/core/facilities/featureproviding/Feature;)Ljava/lang/Object;", "getBehaviourValueOrNull", "getBehaviourValueConfigOrNull", "Lkotlin/Pair;", "Value", "Config", "valueKClass", "configKClass", "setUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "onComplete", "Lkotlin/Function0;", "setGuest", "guestId", "", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "reset", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void clear() {
            FeatureProviders.mProviders.clear();
        }

        public final void add(IFeatureProvider tracker) {
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            FeatureProviders.mProviders.add(tracker);
        }

        public final boolean isEnabled(Feature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Iterator it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                Boolean isEnabled = ((IFeatureProvider) it.next()).isEnabled(feature);
                if (isEnabled != null) {
                    return isEnabled.booleanValue();
                }
            }
            return false;
        }

        public final <T> T getBehaviourConfigOrNull(Feature feature, KClass<T> kClass) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Iterator<T> it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                T t = (T) ((IFeatureProvider) it.next()).getBehaviourConfigOrNull(feature, kClass);
                if (t != null) {
                    return t;
                }
            }
            return null;
        }

        public final /* synthetic */ <T> T getBehaviourConfigOrNull(Feature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            return (T) getBehaviourConfigOrNull(feature, Reflection.getOrCreateKotlinClass(Object.class));
        }

        public final <T> T getBehaviourValueOrNull(Feature feature, KClass<T> kClass) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(kClass, "kClass");
            Iterator<T> it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                T t = (T) ((IFeatureProvider) it.next()).getBehaviourValueOrNull(feature, kClass);
                if (t != null) {
                    return t;
                }
            }
            return null;
        }

        public final /* synthetic */ <T> T getBehaviourValueOrNull(Feature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            return (T) getBehaviourValueOrNull(feature, Reflection.getOrCreateKotlinClass(Object.class));
        }

        public final <Value, Config> Pair<Value, Config> getBehaviourValueConfigOrNull(Feature feature, KClass<Value> valueKClass, KClass<Config> configKClass) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.checkNotNullParameter(valueKClass, "valueKClass");
            Intrinsics.checkNotNullParameter(configKClass, "configKClass");
            Iterator it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                Pair<Value, Config> behaviourValueConfigOrNull = ((IFeatureProvider) it.next()).getBehaviourValueConfigOrNull(feature, valueKClass, configKClass);
                if (behaviourValueConfigOrNull != null) {
                    return behaviourValueConfigOrNull;
                }
            }
            return null;
        }

        public final /* synthetic */ <Value, Config> Pair<Value, Config> getBehaviourValueConfigOrNull(Feature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            Intrinsics.reifiedOperationMarker(4, "Value");
            KClass<Value> orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(4, "Config");
            return getBehaviourValueConfigOrNull(feature, orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Object.class));
        }

        public final void setUser(UserEntity user, final Function0<Unit> onComplete) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = FeatureProviders.mProviders.size();
            setUser$checkCompletion(intRef, onComplete);
            Iterator it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                ((IFeatureProvider) it.next()).setUser(user, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.FeatureProviders$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit user$lambda$9$lambda$8;
                        user$lambda$9$lambda$8 = FeatureProviders.Companion.setUser$lambda$9$lambda$8(Ref.IntRef.this, onComplete);
                        return user$lambda$9$lambda$8;
                    }
                });
            }
        }

        private static final void setUser$checkCompletion(Ref.IntRef intRef, Function0<Unit> function0) {
            intRef.element--;
            if (intRef.element < 0) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUser$lambda$9$lambda$8(Ref.IntRef intRef, Function0 function0) {
            setUser$checkCompletion(intRef, function0);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void setGuest$default(Companion companion, String str, PlatformEntity platformEntity, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.FeatureProviders$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
            }
            companion.setGuest(str, platformEntity, function0);
        }

        public final void setGuest(String guestId, PlatformEntity platform, final Function0<Unit> onComplete) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = FeatureProviders.mProviders.size();
            setGuest$checkCompletion$11(intRef, onComplete);
            Iterator it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                ((IFeatureProvider) it.next()).setGuest(guestId, platform, new Function0() { // from class: com.moneyfarm.core.facilities.featureproviding.FeatureProviders$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit guest$lambda$13$lambda$12;
                        guest$lambda$13$lambda$12 = FeatureProviders.Companion.setGuest$lambda$13$lambda$12(Ref.IntRef.this, onComplete);
                        return guest$lambda$13$lambda$12;
                    }
                });
            }
        }

        private static final void setGuest$checkCompletion$11(Ref.IntRef intRef, Function0<Unit> function0) {
            intRef.element--;
            if (intRef.element < 0) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setGuest$lambda$13$lambda$12(Ref.IntRef intRef, Function0 function0) {
            setGuest$checkCompletion$11(intRef, function0);
            return Unit.INSTANCE;
        }

        public final void reset() {
            Iterator it = FeatureProviders.mProviders.iterator();
            while (it.hasNext()) {
                ((IFeatureProvider) it.next()).reset();
            }
        }
    }

    public final void reset() {
        INSTANCE.reset();
    }
}
