package com.moneyfarm.sections.developeroptions.fragments.utils;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.ViewUtils;
import com.moneyfarm.databinding.ScreenDeveloperOptionsWizardSettingsBinding;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.tools.DevelopmentConstantsKt;
import com.moneyfarm.ui.FormItemInputTextView;
import com.moneyfarm.ui.FormItemView;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.SelectionDetailedView;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsUtilsWizardSettingsFragment.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/utils/DevOptsUtilsWizardSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "defaultIPAddress", "", "defaultPort", "binding", "Lcom/moneyfarm/databinding/ScreenDeveloperOptionsWizardSettingsBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsUtilsWizardSettingsFragment extends Fragment {
    public static final int $stable = 8;
    private ScreenDeveloperOptionsWizardSettingsBinding binding;
    private final String defaultIPAddress = "127.0.0.1";
    private final String defaultPort = "9941";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (container == null) {
            return null;
        }
        ScreenDeveloperOptionsWizardSettingsBinding inflate = ScreenDeveloperOptionsWizardSettingsBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        DeveloperOptionsActivity.Companion companion = DeveloperOptionsActivity.INSTANCE;
        DevOptsUtilsWizardSettingsFragment devOptsUtilsWizardSettingsFragment = this;
        DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.WizardSettings;
        View[] viewArr = new View[1];
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding = null;
        }
        ScrollView root = screenDeveloperOptionsWizardSettingsBinding.getRoot();
        final SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(root.getContext());
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding2 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding2 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding2.wizardSettingsLocalHeader.setTitle("Server configuration");
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding3 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding3 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding3.wizardSettingsLocalHeader.setSubtitle("Configure the App to use a different Wizard server");
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding4 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding4 = null;
        }
        SelectionDetailedView.setText$default(screenDeveloperOptionsWizardSettingsBinding4.wizardSettingsLocalCustomIpEnable, "Enable custom server", null, null, 6, null);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding5 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding5 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding5.wizardSettingsLocalCustomIpEnable.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment$onCreateView$1$1
            @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
            public void onCheckedChanged(boolean checked) {
                DevOptsUtilsWizardSettingsFragment.onCreateView$lambda$5$setEnabled(this, defaultSharedPreferences, checked);
                defaultSharedPreferences.edit().putBoolean(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD, checked).apply();
            }
        });
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding6 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding6 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding6.wizardSettingsLocalCustomIpEnable.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsUtilsWizardSettingsFragment.onCreateView$lambda$5$lambda$0(DevOptsUtilsWizardSettingsFragment.this, view);
            }
        });
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding7 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding7 = null;
        }
        SelectionBaseView.showCheckbox$default(screenDeveloperOptionsWizardSettingsBinding7.wizardSettingsLocalCustomIpEnable, defaultSharedPreferences.getBoolean(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD, false), false, 2, null);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding8 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding8 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding8.wizardSettingsLocalCustomIpAddress.getInput().setInputType(3);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding9 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding9 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding9.wizardSettingsLocalCustomIpAddress.setLabelText("IP Address");
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding10 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding10 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding10.wizardSettingsLocalCustomIpAddress.setHintText(this.defaultIPAddress);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding11 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding11 = null;
        }
        FormItemInputTextView formItemInputTextView = screenDeveloperOptionsWizardSettingsBinding11.wizardSettingsLocalCustomIpAddress;
        String string = defaultSharedPreferences.getString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_IP_ADDRESS, "");
        if (Intrinsics.areEqual(string, this.defaultIPAddress)) {
            string = "";
        }
        formItemInputTextView.setText(string);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding12 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding12 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding12.wizardSettingsLocalCustomIpAddress.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$5$lambda$2;
                onCreateView$lambda$5$lambda$2 = DevOptsUtilsWizardSettingsFragment.onCreateView$lambda$5$lambda$2(defaultSharedPreferences, this, (Editable) obj);
                return onCreateView$lambda$5$lambda$2;
            }
        });
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding13 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding13 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding13.wizardSettingsLocalCustomIpPort.getInput().setInputType(3);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding14 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding14 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding14.wizardSettingsLocalCustomIpPort.setLabelText("Port");
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding15 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding15 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding15.wizardSettingsLocalCustomIpPort.setHintText(this.defaultPort);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding16 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding16 = null;
        }
        FormItemInputTextView formItemInputTextView2 = screenDeveloperOptionsWizardSettingsBinding16.wizardSettingsLocalCustomIpPort;
        String string2 = defaultSharedPreferences.getString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_PORT, "");
        formItemInputTextView2.setText(Intrinsics.areEqual(string2, this.defaultPort) ? "" : string2);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding17 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding17 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding17.wizardSettingsLocalCustomIpPort.afterTextChanged(new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreateView$lambda$5$lambda$4;
                onCreateView$lambda$5$lambda$4 = DevOptsUtilsWizardSettingsFragment.onCreateView$lambda$5$lambda$4(defaultSharedPreferences, this, (Editable) obj);
                return onCreateView$lambda$5$lambda$4;
            }
        });
        ViewUtils.Companion companion2 = ViewUtils.INSTANCE;
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding18 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding18 = null;
        }
        companion2.setOnEditorEnterListener(screenDeveloperOptionsWizardSettingsBinding18.wizardSettingsLocalCustomIpAddress.getInput(), new ViewUtils.SimpleCallback() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment$onCreateView$1$7
            @Override // com.moneyfarm.core.utils.ViewUtils.SimpleCallback
            public void onCallback() {
                ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding19;
                screenDeveloperOptionsWizardSettingsBinding19 = DevOptsUtilsWizardSettingsFragment.this.binding;
                if (screenDeveloperOptionsWizardSettingsBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenDeveloperOptionsWizardSettingsBinding19 = null;
                }
                FormItemView.showKeyboard$default(screenDeveloperOptionsWizardSettingsBinding19.wizardSettingsLocalCustomIpPort, null, 1, null);
            }
        });
        ViewUtils.Companion companion3 = ViewUtils.INSTANCE;
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding19 = this.binding;
        if (screenDeveloperOptionsWizardSettingsBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding19 = null;
        }
        companion3.setOnEditorEnterListener(screenDeveloperOptionsWizardSettingsBinding19.wizardSettingsLocalCustomIpPort.getInput(), new ViewUtils.SimpleCallback() { // from class: com.moneyfarm.sections.developeroptions.fragments.utils.DevOptsUtilsWizardSettingsFragment$onCreateView$1$8
            @Override // com.moneyfarm.core.utils.ViewUtils.SimpleCallback
            public void onCallback() {
                ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding20;
                CommonUtils.Companion companion4 = CommonUtils.INSTANCE;
                screenDeveloperOptionsWizardSettingsBinding20 = DevOptsUtilsWizardSettingsFragment.this.binding;
                if (screenDeveloperOptionsWizardSettingsBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    screenDeveloperOptionsWizardSettingsBinding20 = null;
                }
                companion4.closeKeyboard(screenDeveloperOptionsWizardSettingsBinding20.wizardSettingsLocalCustomIpPort.getInput());
            }
        });
        onCreateView$lambda$5$setEnabled(this, defaultSharedPreferences, defaultSharedPreferences.getBoolean(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD, false));
        Intrinsics.checkNotNullExpressionValue(root, "let(...)");
        viewArr[0] = root;
        return companion.setupView(devOptsUtilsWizardSettingsFragment, mode, inflater, container, viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5$setEnabled(DevOptsUtilsWizardSettingsFragment devOptsUtilsWizardSettingsFragment, SharedPreferences sharedPreferences, boolean z) {
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding = devOptsUtilsWizardSettingsFragment.binding;
        if (screenDeveloperOptionsWizardSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding = null;
        }
        screenDeveloperOptionsWizardSettingsBinding.wizardSettingsLocalCustomIpPort.enableClearInput(z);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding2 = devOptsUtilsWizardSettingsFragment.binding;
        if (screenDeveloperOptionsWizardSettingsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding2 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding2.wizardSettingsLocalCustomIpPort.enable(z);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding3 = devOptsUtilsWizardSettingsFragment.binding;
        if (screenDeveloperOptionsWizardSettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding3 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding3.wizardSettingsLocalCustomIpAddress.enableClearInput(z);
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding4 = devOptsUtilsWizardSettingsFragment.binding;
        if (screenDeveloperOptionsWizardSettingsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding4 = null;
        }
        screenDeveloperOptionsWizardSettingsBinding4.wizardSettingsLocalCustomIpAddress.enable(z);
        if (z) {
            if (!sharedPreferences.contains(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_IP_ADDRESS)) {
                sharedPreferences.edit().putString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_IP_ADDRESS, devOptsUtilsWizardSettingsFragment.defaultIPAddress).apply();
            }
            if (!sharedPreferences.contains(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_PORT)) {
                sharedPreferences.edit().putString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_PORT, devOptsUtilsWizardSettingsFragment.defaultPort).apply();
            }
            ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding5 = devOptsUtilsWizardSettingsFragment.binding;
            if (screenDeveloperOptionsWizardSettingsBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDeveloperOptionsWizardSettingsBinding5 = null;
            }
            FormItemView.showKeyboard$default(screenDeveloperOptionsWizardSettingsBinding5.wizardSettingsLocalCustomIpAddress, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5$lambda$0(DevOptsUtilsWizardSettingsFragment devOptsUtilsWizardSettingsFragment, View view) {
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding = devOptsUtilsWizardSettingsFragment.binding;
        if (screenDeveloperOptionsWizardSettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding = null;
        }
        SelectionDetailedView selectionDetailedView = screenDeveloperOptionsWizardSettingsBinding.wizardSettingsLocalCustomIpEnable;
        ScreenDeveloperOptionsWizardSettingsBinding screenDeveloperOptionsWizardSettingsBinding2 = devOptsUtilsWizardSettingsFragment.binding;
        if (screenDeveloperOptionsWizardSettingsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenDeveloperOptionsWizardSettingsBinding2 = null;
        }
        SelectionBaseView.showCheckbox$default(selectionDetailedView, !screenDeveloperOptionsWizardSettingsBinding2.wizardSettingsLocalCustomIpEnable.isChecked(), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$2(SharedPreferences sharedPreferences, DevOptsUtilsWizardSettingsFragment devOptsUtilsWizardSettingsFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        sharedPreferences.edit().putString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_IP_ADDRESS, it.length() == 0 ? devOptsUtilsWizardSettingsFragment.defaultIPAddress : it.toString()).apply();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$5$lambda$4(SharedPreferences sharedPreferences, DevOptsUtilsWizardSettingsFragment devOptsUtilsWizardSettingsFragment, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        sharedPreferences.edit().putString(DevelopmentConstantsKt.SH_PREF_CUSTOM_WIZARD_PORT, it.length() == 0 ? devOptsUtilsWizardSettingsFragment.defaultPort : it.toString()).apply();
        return Unit.INSTANCE;
    }
}
