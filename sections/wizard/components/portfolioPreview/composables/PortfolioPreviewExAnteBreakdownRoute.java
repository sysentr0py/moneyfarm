package com.moneyfarm.sections.wizard.components.portfolioPreview.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;

/* compiled from: PortfolioPreviewExAnteBreakdownRoute.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute;", "", "MainContent", "StaticFeesBottomSheet", "Companion", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute$MainContent;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute$StaticFeesBottomSheet;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes11.dex */
public interface PortfolioPreviewExAnteBreakdownRoute {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: PortfolioPreviewExAnteBreakdownRoute.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<PortfolioPreviewExAnteBreakdownRoute> serializer() {
            return new SealedClassSerializer("com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute", Reflection.getOrCreateKotlinClass(PortfolioPreviewExAnteBreakdownRoute.class), new KClass[]{Reflection.getOrCreateKotlinClass(MainContent.class), Reflection.getOrCreateKotlinClass(StaticFeesBottomSheet.class)}, new KSerializer[]{new ObjectSerializer("com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute.MainContent", MainContent.INSTANCE, new Annotation[0]), new ObjectSerializer("com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute.StaticFeesBottomSheet", StaticFeesBottomSheet.INSTANCE, new Annotation[0])}, new Annotation[0]);
        }
    }

    /* compiled from: PortfolioPreviewExAnteBreakdownRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bJ\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute$MainContent;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final /* data */ class MainContent implements PortfolioPreviewExAnteBreakdownRoute {
        public static final int $stable = 0;
        public static final MainContent INSTANCE = new MainContent();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute$MainContent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = PortfolioPreviewExAnteBreakdownRoute.MainContent._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MainContent)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 809870609;
        }

        public String toString() {
            return "MainContent";
        }

        private MainContent() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute.MainContent", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<MainContent> serializer() {
            return get$cachedSerializer();
        }
    }

    /* compiled from: PortfolioPreviewExAnteBreakdownRoute.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\rJ\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute$StaticFeesBottomSheet;", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/composables/PortfolioPreviewExAnteBreakdownRoute;", "<init>", "()V", "ROUTE", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes11.dex */
    public static final /* data */ class StaticFeesBottomSheet implements PortfolioPreviewExAnteBreakdownRoute {
        public static final int $stable = 0;
        public static final String ROUTE = "PortfolioPreviewExAnteBreakdownRoute.StaticFeesBottomSheet";
        public static final StaticFeesBottomSheet INSTANCE = new StaticFeesBottomSheet();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute$StaticFeesBottomSheet$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = PortfolioPreviewExAnteBreakdownRoute.StaticFeesBottomSheet._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StaticFeesBottomSheet)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1618716938;
        }

        public String toString() {
            return "StaticFeesBottomSheet";
        }

        private StaticFeesBottomSheet() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute.StaticFeesBottomSheet", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<StaticFeesBottomSheet> serializer() {
            return get$cachedSerializer();
        }
    }
}
