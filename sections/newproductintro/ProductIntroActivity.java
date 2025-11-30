package com.moneyfarm.sections.newproductintro;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroActivity.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroActivity;", "Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroActivity extends AbsNavigationFlowActivity<ProductIntroRoute> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductIntroActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppRoute.RouteToNewProductIntroPage.LaunchMode.values().length];
            try {
                iArr[AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToName.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToNameIsTransfer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: ProductIntroActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "type", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;", "instrumentId", "", "isRecurring", "", "(Landroid/content/Context;Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;Ljava/lang/String;Ljava/lang/Boolean;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void launch$default(Companion companion, Context context, ProductIntroType productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode launchMode, String str, Boolean bool, int i, Object obj) {
            if ((i & 8) != 0) {
                str = null;
            }
            if ((i & 16) != 0) {
                bool = null;
            }
            companion.launch(context, productIntroType, launchMode, str, bool);
        }

        public final void launch(Context context, ProductIntroType type, AppRoute.RouteToNewProductIntroPage.LaunchMode launchMode, String instrumentId, Boolean isRecurring) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (type != null) {
                Intent intent = new Intent(context, (Class<?>) ProductIntroActivity.class);
                intent.putExtra("productIntroType", type);
                intent.putExtra(ProductIntroRoute.LAUNCH_MODE, launchMode);
                intent.putExtra("instrumentId", instrumentId);
                intent.putExtra(ProductIntroRoute.IS_RECURRING, isRecurring);
                context.startActivity(intent);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object obj;
        Object obj2;
        ProductIntroRoute.ProductIntroDetail productIntroDetail;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj = intent.getSerializableExtra(ProductIntroRoute.LAUNCH_MODE, AppRoute.RouteToNewProductIntroPage.LaunchMode.class);
        } else {
            Object serializableExtra = intent.getSerializableExtra(ProductIntroRoute.LAUNCH_MODE);
            if (!(serializableExtra instanceof AppRoute.RouteToNewProductIntroPage.LaunchMode)) {
                serializableExtra = null;
            }
            obj = (Serializable) ((AppRoute.RouteToNewProductIntroPage.LaunchMode) serializableExtra);
        }
        AppRoute.RouteToNewProductIntroPage.LaunchMode launchMode = (AppRoute.RouteToNewProductIntroPage.LaunchMode) obj;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            obj2 = intent2.getSerializableExtra("productIntroType", ProductIntroType.class);
        } else {
            Object serializableExtra2 = intent2.getSerializableExtra("productIntroType");
            if (!(serializableExtra2 instanceof ProductIntroType)) {
                serializableExtra2 = null;
            }
            obj2 = (Serializable) ((ProductIntroType) serializableExtra2);
        }
        if (obj2 != null) {
            ProductIntroType productIntroType = (ProductIntroType) obj2;
            String stringExtra = getIntent().getStringExtra("instrumentId");
            Boolean valueOf = Boolean.valueOf(getIntent().getBooleanExtra(ProductIntroRoute.IS_RECURRING, false));
            valueOf.getClass();
            Boolean bool = getIntent().hasExtra(ProductIntroRoute.IS_RECURRING) ? valueOf : null;
            int i = launchMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[launchMode.ordinal()];
            if (i == -1) {
                productIntroDetail = new ProductIntroRoute.ProductIntroDetail(productIntroType, false);
            } else if (i == 1) {
                productIntroDetail = new ProductIntroRoute.ProductIntroDetail(productIntroType, true);
            } else if (i == 2) {
                productIntroDetail = new ProductIntroRoute.ProductIntroName(productIntroType, null, null, stringExtra, bool);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                productIntroDetail = new ProductIntroRoute.ProductIntroName(productIntroType, true, true, stringExtra, bool);
            }
            setGraphById(R.navigation.new_product_intro_nav, productIntroDetail);
            return;
        }
        throw new IllegalArgumentException("Cannot launch this flow without productIntroType".toString());
    }
}
