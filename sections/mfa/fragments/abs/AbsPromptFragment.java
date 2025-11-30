package com.moneyfarm.sections.mfa.fragments.abs;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.ScreenMfaPromptBinding;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.fragments.AbsPagerWrapperFragment;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.BottomSheetWrapContentContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: AbsPromptFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010'\u001a\u00020(H\u0014J\u0016\u0010)\u001a\u00020%2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020%0+H\u0004R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0012\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u0017X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/abs/AbsPromptFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "infoImage", "", "getInfoImage", "()I", "infoTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getInfoTitle-JxLJQgU", "()Ljava/lang/String;", "infoTitleParams", "", "Lcom/moneyfarm/i18n/MfSParam;", "getInfoTitleParams", "()[Lcom/moneyfarm/i18n/MfSParam;", "[Lcom/moneyfarm/i18n/MfSParam;", "infoCaption", "getInfoCaption-JxLJQgU", "infoCaptionParams", "getInfoCaptionParams", "binding", "Lcom/moneyfarm/databinding/ScreenMfaPromptBinding;", "getBinding", "()Lcom/moneyfarm/databinding/ScreenMfaPromptBinding;", "setBinding", "(Lcom/moneyfarm/databinding/ScreenMfaPromptBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "isContinueEnabled", "", "showNotificationsRationaleBottomsheet", "onDeny", "Lkotlin/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsPromptFragment extends AbsMFAFragment {
    public static final int $stable = 8;
    protected ScreenMfaPromptBinding binding;
    private final MfSParam[] infoTitleParams = new MfSParam[0];
    private final MfSParam[] infoCaptionParams = new MfSParam[0];

    /* renamed from: getInfoCaption-JxLJQgU, reason: not valid java name */
    public abstract String getInfoCaption();

    public abstract int getInfoImage();

    /* renamed from: getInfoTitle-JxLJQgU, reason: not valid java name */
    public abstract String getInfoTitle();

    @Override // com.moneyfarm.sections.mfa.fragments.AbsMFAFragment
    protected boolean isContinueEnabled() {
        return true;
    }

    public MfSParam[] getInfoTitleParams() {
        return this.infoTitleParams;
    }

    public MfSParam[] getInfoCaptionParams() {
        return this.infoCaptionParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ScreenMfaPromptBinding getBinding() {
        ScreenMfaPromptBinding screenMfaPromptBinding = this.binding;
        if (screenMfaPromptBinding != null) {
            return screenMfaPromptBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    protected final void setBinding(ScreenMfaPromptBinding screenMfaPromptBinding) {
        Intrinsics.checkNotNullParameter(screenMfaPromptBinding, "<set-?>");
        this.binding = screenMfaPromptBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenMfaPromptBinding inflate = ScreenMfaPromptBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setBinding(inflate);
        LinearLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        HeaderIconMarkdown headerIconMarkdown = getBinding().mfaPromptHeader;
        HeaderIconMarkdown headerIconMarkdown2 = headerIconMarkdown;
        HeaderBaseMarkdown.setPaddingRes$default(headerIconMarkdown2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), null, 10, null);
        HeaderIconMarkdown.setIcon$default(headerIconMarkdown, getInfoImage(), null, 2, null);
        MfS.Companion companion = MfS.INSTANCE;
        String infoTitle = getInfoTitle();
        MfSParam[] infoTitleParams = getInfoTitleParams();
        HeaderBaseMarkdown.setTitle$default(headerIconMarkdown2, companion.m12700smithersCeaDx_A(infoTitle, (MfSParam[]) Arrays.copyOf(infoTitleParams, infoTitleParams.length)), 0, 2, null);
        MfS.Companion companion2 = MfS.INSTANCE;
        String infoCaption = getInfoCaption();
        MfSParam[] infoCaptionParams = getInfoCaptionParams();
        HeaderBaseMarkdown.setMarkdown$default(headerIconMarkdown2, companion2.m12700smithersCeaDx_A(infoCaption, (MfSParam[]) Arrays.copyOf(infoCaptionParams, infoCaptionParams.length)), 0, Integer.valueOf(com.moneyfarm.designSystem.R.color.TextParagraphRegular), 2, null);
        ButtonSimple buttonSimple = getBinding().mfaPromptCTASkip;
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(getCtaSecondaryLabel(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbsPromptFragment.onViewCreated$lambda$2$lambda$1(AbsPromptFragment.this, view2);
            }
        });
        Intrinsics.checkNotNull(buttonSimple);
        buttonSimple.setVisibility(MfSSmithersKey.m12706equalsimpl0(getCtaSecondaryLabel(), MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU()) ? 8 : 0);
        checkContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2$lambda$1(AbsPromptFragment absPromptFragment, View view) {
        absPromptFragment.getCtaSecondaryCallback().invoke();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showNotificationsRationaleBottomsheet(final Function0<Unit> onDeny) {
        Intrinsics.checkNotNullParameter(onDeny, "onDeny");
        final BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        AbsPagerWrapperFragment parent = getParent();
        Context requireContext = getParent().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        BottomSheetWrapContentContent bottomSheetWrapContentContent = new BottomSheetWrapContentContent(requireContext, null, 0, 6, null);
        BottomSheetWrapContentContent.setUniconsIconWithRoundBG$default(bottomSheetWrapContentContent, HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null);
        bottomSheetWrapContentContent.setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13010getAlertMfaMissignNotificationPermissionsTitleJxLJQgU(), new MfSParam[0]));
        bottomSheetWrapContentContent.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13009getAlertMfaMissignNotificationPermissionsDescriptionJxLJQgU(), new MfSParam[0]));
        bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13007getAlertMfaMissignNotificationPermissionsActionNotNowJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsPromptFragment.showNotificationsRationaleBottomsheet$lambda$6$lambda$5$lambda$3(BottomSheetWrapContentDialog.this, onDeny, view);
            }
        });
        bottomSheetWrapContentContent.setButton(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13008getAlertMfaMissignNotificationPermissionsActionSettingsJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, new View.OnClickListener() { // from class: com.moneyfarm.sections.mfa.fragments.abs.AbsPromptFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsPromptFragment.showNotificationsRationaleBottomsheet$lambda$6$lambda$5$lambda$4(BottomSheetWrapContentDialog.this, this, view);
            }
        });
        Unit unit = Unit.INSTANCE;
        bottomSheetWrapContentDialog.show(parent, bottomSheetWrapContentContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNotificationsRationaleBottomsheet$lambda$6$lambda$5$lambda$3(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, Function0 function0, View view) {
        bottomSheetWrapContentDialog.dismiss();
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNotificationsRationaleBottomsheet$lambda$6$lambda$5$lambda$4(BottomSheetWrapContentDialog bottomSheetWrapContentDialog, AbsPromptFragment absPromptFragment, View view) {
        bottomSheetWrapContentDialog.dismiss();
        bottomSheetWrapContentDialog.startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").addFlags(SQLiteDatabase.CREATE_IF_NECESSARY).putExtra("android.provider.extra.APP_PACKAGE", absPromptFragment.requireContext().getPackageName()));
    }
}
