package com.moneyfarm.sections.recurringOrder;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NamedNavArgument;
import androidx.navigation.NamedNavArgumentKt;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavType;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: RecurringOrderDetailsRoute.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00062\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0002\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute;", "", "Main", "Cancel", "CancelPrompt", "NextPurchaseEstimate", "Companion", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Cancel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Main;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes10.dex */
public interface RecurringOrderDetailsRoute {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: RecurringOrderDetailsRoute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<RecurringOrderDetailsRoute> serializer() {
            return new SealedClassSerializer("com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute", Reflection.getOrCreateKotlinClass(RecurringOrderDetailsRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(Cancel.class), Reflection.getOrCreateKotlinClass(Main.class)}, new KSerializer[]{RecurringOrderDetailsRoute$Cancel$$serializer.INSTANCE, new ObjectSerializer("com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute.Main", Main.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }

    /* compiled from: RecurringOrderDetailsRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Main;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Main implements RecurringOrderDetailsRoute {
        public static final int $stable = 0;
        public static final Main INSTANCE = new Main();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute$Main$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = RecurringOrderDetailsRoute.Main._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Main)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 740308429;
        }

        public String toString() {
            return "Main";
        }

        private Main() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute.Main", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Main> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: RecurringOrderDetailsRoute.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Cancel;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute;", "orderId", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOrderId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_playStoreRelease", "$serializer", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes10.dex */
    public static final /* data */ class Cancel implements RecurringOrderDetailsRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String orderId;

        public static /* synthetic */ Cancel copy$default(Cancel cancel, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancel.orderId;
            }
            return cancel.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        public final Cancel copy(String orderId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            return new Cancel(orderId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cancel) && Intrinsics.areEqual(this.orderId, ((Cancel) other).orderId);
        }

        public int hashCode() {
            return this.orderId.hashCode();
        }

        public String toString() {
            return "Cancel(orderId=" + this.orderId + ")";
        }

        /* compiled from: RecurringOrderDetailsRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Cancel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$Cancel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Cancel> serializer() {
                return RecurringOrderDetailsRoute$Cancel$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Cancel(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, RecurringOrderDetailsRoute$Cancel$$serializer.INSTANCE.getDescriptor());
            }
            this.orderId = str;
        }

        public Cancel(String orderId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.orderId = orderId;
        }

        public final String getOrderId() {
            return this.orderId;
        }
    }

    /* compiled from: RecurringOrderDetailsRoute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$CancelPrompt;", "", CancelPrompt.ORDER_ID_KEY, "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "buildRoute", "buildRoute-impl", "equals", "", Request.JsonKeys.OTHER, "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class CancelPrompt {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final String ORDER_ID_KEY = "orderId";
        private static final String ROUTE_PATH = "cancel_prompt";
        private final String orderId;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ CancelPrompt m20815boximpl(String str) {
            return new CancelPrompt(str);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static String m20817constructorimpl(String orderId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            return orderId;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m20818equalsimpl(String str, Object obj) {
            return (obj instanceof CancelPrompt) && Intrinsics.areEqual(str, ((CancelPrompt) obj).m20822unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m20819equalsimpl0(String str, String str2) {
            return Intrinsics.areEqual(str, str2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m20820hashCodeimpl(String str) {
            return str.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m20821toStringimpl(String str) {
            return "CancelPrompt(orderId=" + str + ")";
        }

        public boolean equals(Object obj) {
            return m20818equalsimpl(this.orderId, obj);
        }

        public int hashCode() {
            return m20820hashCodeimpl(this.orderId);
        }

        public String toString() {
            return m20821toStringimpl(this.orderId);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m20822unboximpl() {
            return this.orderId;
        }

        private /* synthetic */ CancelPrompt(String str) {
            this.orderId = str;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        /* renamed from: buildRoute-impl, reason: not valid java name */
        public static final String m20816buildRouteimpl(String str) {
            return "cancel_prompt/" + str;
        }

        /* compiled from: RecurringOrderDetailsRoute.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$CancelPrompt$Companion;", "", "<init>", "()V", "ROUTE_PATH", "", "ORDER_ID_KEY", "routeTemplate", "getRouteTemplate", "()Ljava/lang/String;", "arguments", "", "Landroidx/navigation/NamedNavArgument;", "getArguments", "()Ljava/util/List;", "fromNavBackStackEntry", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$CancelPrompt;", "backStackEntry", "Landroidx/navigation/NavBackStackEntry;", "fromNavBackStackEntry-LxUi4JE", "(Landroidx/navigation/NavBackStackEntry;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getRouteTemplate() {
                return "cancel_prompt/{orderId}";
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit _get_arguments_$lambda$0(NavArgumentBuilder navArgument) {
                Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
                navArgument.setType(NavType.StringType);
                return Unit.INSTANCE;
            }

            public final List<NamedNavArgument> getArguments() {
                return CollectionsKt.listOf(NamedNavArgumentKt.navArgument(CancelPrompt.ORDER_ID_KEY, new Function1() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute$CancelPrompt$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit _get_arguments_$lambda$0;
                        _get_arguments_$lambda$0 = RecurringOrderDetailsRoute.CancelPrompt.Companion._get_arguments_$lambda$0((NavArgumentBuilder) obj);
                        return _get_arguments_$lambda$0;
                    }
                }));
            }

            /* renamed from: fromNavBackStackEntry-LxUi4JE, reason: not valid java name */
            public final String m20824fromNavBackStackEntryLxUi4JE(NavBackStackEntry backStackEntry) {
                Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
                Bundle arguments = backStackEntry.getArguments();
                String string = arguments != null ? arguments.getString(CancelPrompt.ORDER_ID_KEY) : null;
                if (string != null) {
                    return CancelPrompt.m20817constructorimpl(string);
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
    }

    /* compiled from: RecurringOrderDetailsRoute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$NextPurchaseEstimate;", "", "<init>", "()V", "routeTemplate", "", "getRouteTemplate", "()Ljava/lang/String;", "buildRoute", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class NextPurchaseEstimate {
        public static final int $stable = 0;
        public static final NextPurchaseEstimate INSTANCE = new NextPurchaseEstimate();

        private NextPurchaseEstimate() {
        }

        public final String getRouteTemplate() {
            return "next_purchase_estimate";
        }

        public final String buildRoute() {
            return getRouteTemplate();
        }
    }
}
