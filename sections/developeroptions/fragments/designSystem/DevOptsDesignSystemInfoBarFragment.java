package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemInfoBarFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0014\u0010\u0017\u001a\u00020\u000f*\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0014H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemInfoBarFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "contentPaddingHorizontalRes", "", "getContentPaddingHorizontalRes", "()I", "titlePaddingHorizontalRes", "getTitlePaddingHorizontalRes", "setup", "", "parent", "Landroid/widget/LinearLayout;", "label", "", "Lcom/moneyfarm/ds/components/InfoBar$Style;", "getLabel", "(Lcom/moneyfarm/ds/components/InfoBar$Style;)Ljava/lang/String;", "addEntries", "style", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemInfoBarFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemInfoBar;
    private final int contentPaddingHorizontalRes = R.dimen.CommonMargin0;
    private final int titlePaddingHorizontalRes = R.dimen.CommonMargin16;

    /* compiled from: DevOptsDesignSystemInfoBarFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InfoBar.Style.values().length];
            try {
                iArr[InfoBar.Style.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InfoBar.Style.FEATURE_PRIMARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InfoBar.Style.FEATURE_SECONDARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InfoBar.Style.FEEDBACK_TIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public int getContentPaddingHorizontalRes() {
        return this.contentPaddingHorizontalRes;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public int getTitlePaddingHorizontalRes() {
        return this.titlePaddingHorizontalRes;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Iterator<E> it = InfoBar.Style.getEntries().iterator();
        while (it.hasNext()) {
            addEntries(parent, (InfoBar.Style) it.next());
        }
    }

    private final String getLabel(InfoBar.Style style) {
        int i = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            return Profile.DEFAULT_PROFILE_NAME;
        }
        if (i == 2) {
            return "FeaturePrimary";
        }
        if (i == 3) {
            return "FeatureSecondary";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "FeedbackTip";
    }

    private final void addEntries(LinearLayout linearLayout, InfoBar.Style style) {
        String str = "Style." + getLabel(style) + " - Mode";
        addTitle(linearLayout, str + ".Default");
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InfoBar infoBar = new InfoBar(context, null, 0, 6, null);
        infoBar.setStyle(style);
        infoBar.setText("Short text");
        infoBar.setMode(InfoBar.Mode.Default.INSTANCE);
        Unit unit = Unit.INSTANCE;
        addContent(linearLayout, infoBar);
        addTitle(linearLayout, str + ".Default");
        Context context2 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        InfoBar infoBar2 = new InfoBar(context2, null, 0, 6, null);
        infoBar2.setStyle(style);
        infoBar2.setText(DSExtensionsKt.LOREM_IPSUM_LONG);
        infoBar2.setMode(InfoBar.Mode.Default.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        addContent(linearLayout, infoBar2);
        addTitle(linearLayout, str + ".Clickable");
        Context context3 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        InfoBar infoBar3 = new InfoBar(context3, null, 0, 6, null);
        infoBar3.setStyle(style);
        infoBar3.setText("Short text");
        infoBar3.setMode(new InfoBar.Mode.Clickable(HugeIcons.INSTANCE.getIcon("information-circle"), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoBarFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoBarFragment.addEntries$lambda$4$lambda$3(view);
            }
        }));
        Unit unit3 = Unit.INSTANCE;
        addContent(linearLayout, infoBar3);
        addTitle(linearLayout, str + ".Clickable");
        Context context4 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        InfoBar infoBar4 = new InfoBar(context4, null, 0, 6, null);
        infoBar4.setStyle(style);
        infoBar4.setText(DSExtensionsKt.LOREM_IPSUM_LONG);
        infoBar4.setMode(new InfoBar.Mode.Clickable(HugeIcons.INSTANCE.getIcon("information-circle"), new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemInfoBarFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemInfoBarFragment.addEntries$lambda$6$lambda$5(view);
            }
        }));
        Unit unit4 = Unit.INSTANCE;
        addContent(linearLayout, infoBar4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEntries$lambda$4$lambda$3(View view) {
        Toast.makeText(view.getContext(), "InfoBar clicked!", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEntries$lambda$6$lambda$5(View view) {
        Toast.makeText(view.getContext(), "InfoBar clicked!", 0).show();
    }
}
