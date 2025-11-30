package com.moneyfarm.sections.theme;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.databinding.ScreenThemeVariantsSettingsBinding;
import com.moneyfarm.databinding.ScreenThemeVariantsSettingsItemBinding;
import com.moneyfarm.dialogs.BottomSheetWrapContentDialog;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeVariantsSettings.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0002J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/theme/ThemeVariantsSettings;", "", "<init>", "()V", "setItem", "", "binding", "Lcom/moneyfarm/databinding/ScreenThemeVariantsSettingsBinding;", "itemBinding", "Lcom/moneyfarm/databinding/ScreenThemeVariantsSettingsItemBinding;", "variant", "Lcom/moneyfarm/sections/theme/ThemeVariantsSettings$Variant;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "onVariantSelected", "Lkotlin/Function0;", "updateItem", "updateItems", "showThemeVariantsSettings", "Lcom/moneyfarm/dialogs/BottomSheetWrapContentDialog;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "isDark", "", "context", "Landroid/content/Context;", "Variant", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeVariantsSettings {
    public static final int $stable = 0;
    public static final ThemeVariantsSettings INSTANCE = new ThemeVariantsSettings();

    /* compiled from: ThemeVariantsSettings.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variant.values().length];
            try {
                iArr[Variant.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variant.Dark.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variant.System.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ThemeVariantsSettings() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ThemeVariantsSettings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/theme/ThemeVariantsSettings$Variant;", "", "mode", "", "<init>", "(Ljava/lang/String;II)V", "getMode", "()I", "Light", "Dark", "System", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Variant {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Variant[] $VALUES;
        private final int mode;
        public static final Variant Light = new Variant("Light", 0, 1);
        public static final Variant Dark = new Variant("Dark", 1, 2);
        public static final Variant System = new Variant("System", 2, -1);

        private static final /* synthetic */ Variant[] $values() {
            return new Variant[]{Light, Dark, System};
        }

        public static EnumEntries<Variant> getEntries() {
            return $ENTRIES;
        }

        public static Variant valueOf(String str) {
            return (Variant) Enum.valueOf(Variant.class, str);
        }

        public static Variant[] values() {
            return (Variant[]) $VALUES.clone();
        }

        private Variant(String str, int i, int i2) {
            this.mode = i2;
        }

        public final int getMode() {
            return this.mode;
        }

        static {
            Variant[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    private final void setItem(final ScreenThemeVariantsSettingsBinding binding, ScreenThemeVariantsSettingsItemBinding itemBinding, final Variant variant, final PreferencesManager preferencesManager, final Function0<Unit> onVariantSelected) {
        int i;
        String m17466getThemeVariantLightJxLJQgU;
        int i2 = WhenMappings.$EnumSwitchMapping$0[variant.ordinal()];
        if (i2 == 1) {
            i = R.drawable.ic_theme_variant_light;
            m17466getThemeVariantLightJxLJQgU = MfSSmithersKey.INSTANCE.m17466getThemeVariantLightJxLJQgU();
        } else if (i2 == 2) {
            i = R.drawable.ic_theme_variant_dark;
            m17466getThemeVariantLightJxLJQgU = MfSSmithersKey.INSTANCE.m17465getThemeVariantDarkJxLJQgU();
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.drawable.ic_theme_variant_system;
            m17466getThemeVariantLightJxLJQgU = MfSSmithersKey.INSTANCE.m17467getThemeVariantSystemJxLJQgU();
        }
        itemBinding.themeVariantsSettingsItemImage.setImageResource(i);
        itemBinding.themeVariantsSettingsItemLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(m17466getThemeVariantLightJxLJQgU, new MfSParam[0]));
        itemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.theme.ThemeVariantsSettings$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThemeVariantsSettings.setItem$lambda$1$lambda$0(Function0.this, preferencesManager, variant, binding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$1$lambda$0(Function0 function0, PreferencesManager preferencesManager, Variant variant, ScreenThemeVariantsSettingsBinding screenThemeVariantsSettingsBinding, View view) {
        function0.invoke();
        preferencesManager.setAppCompatDelegateNightMode(variant.getMode());
        AppCompatDelegate.setDefaultNightMode(variant.getMode());
        INSTANCE.updateItems(screenThemeVariantsSettingsBinding, preferencesManager);
    }

    private final void updateItem(ScreenThemeVariantsSettingsItemBinding itemBinding, Variant variant, PreferencesManager preferencesManager) {
        int i;
        ImageView themeVariantsSettingsItemState = itemBinding.themeVariantsSettingsItemState;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsItemState, "themeVariantsSettingsItemState");
        if (preferencesManager.getAppCompatDelegateNightMode() == variant.getMode()) {
            i = com.moneyfarm.designSystem.R.drawable.ic_radio_button_filled;
        } else {
            i = com.moneyfarm.designSystem.R.drawable.ic_radio_button_empty;
        }
        isNotAttached.setImageResourceAndHideIfEmpty(themeVariantsSettingsItemState, i);
    }

    private final void updateItems(ScreenThemeVariantsSettingsBinding binding, PreferencesManager preferencesManager) {
        ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantLight = binding.themeVariantsSettingsVariantLight;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsVariantLight, "themeVariantsSettingsVariantLight");
        updateItem(themeVariantsSettingsVariantLight, Variant.Light, preferencesManager);
        ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantDark = binding.themeVariantsSettingsVariantDark;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsVariantDark, "themeVariantsSettingsVariantDark");
        updateItem(themeVariantsSettingsVariantDark, Variant.Dark, preferencesManager);
        ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantSystem = binding.themeVariantsSettingsVariantSystem;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsVariantSystem, "themeVariantsSettingsVariantSystem");
        updateItem(themeVariantsSettingsVariantSystem, Variant.System, preferencesManager);
    }

    public final BottomSheetWrapContentDialog showThemeVariantsSettings(Fragment fragment, PreferencesManager preferencesManager, final Function0<Unit> onVariantSelected) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(onVariantSelected, "onVariantSelected");
        ScreenThemeVariantsSettingsBinding inflate = ScreenThemeVariantsSettingsBinding.inflate(LayoutInflater.from(fragment.requireContext()));
        inflate.themeVariantsSettingsTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17468getThemeVariantsSettingsTitleJxLJQgU(), new MfSParam[0]));
        ThemeVariantsSettings themeVariantsSettings = INSTANCE;
        Intrinsics.checkNotNull(inflate);
        ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantLight = inflate.themeVariantsSettingsVariantLight;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsVariantLight, "themeVariantsSettingsVariantLight");
        themeVariantsSettings.setItem(inflate, themeVariantsSettingsVariantLight, Variant.Light, preferencesManager, new Function0() { // from class: com.moneyfarm.sections.theme.ThemeVariantsSettings$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showThemeVariantsSettings$lambda$5$lambda$2;
                showThemeVariantsSettings$lambda$5$lambda$2 = ThemeVariantsSettings.showThemeVariantsSettings$lambda$5$lambda$2(Function0.this);
                return showThemeVariantsSettings$lambda$5$lambda$2;
            }
        });
        ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantDark = inflate.themeVariantsSettingsVariantDark;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsVariantDark, "themeVariantsSettingsVariantDark");
        themeVariantsSettings.setItem(inflate, themeVariantsSettingsVariantDark, Variant.Dark, preferencesManager, new Function0() { // from class: com.moneyfarm.sections.theme.ThemeVariantsSettings$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showThemeVariantsSettings$lambda$5$lambda$3;
                showThemeVariantsSettings$lambda$5$lambda$3 = ThemeVariantsSettings.showThemeVariantsSettings$lambda$5$lambda$3(Function0.this);
                return showThemeVariantsSettings$lambda$5$lambda$3;
            }
        });
        ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantSystem = inflate.themeVariantsSettingsVariantSystem;
        Intrinsics.checkNotNullExpressionValue(themeVariantsSettingsVariantSystem, "themeVariantsSettingsVariantSystem");
        themeVariantsSettings.setItem(inflate, themeVariantsSettingsVariantSystem, Variant.System, preferencesManager, new Function0() { // from class: com.moneyfarm.sections.theme.ThemeVariantsSettings$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showThemeVariantsSettings$lambda$5$lambda$4;
                showThemeVariantsSettings$lambda$5$lambda$4 = ThemeVariantsSettings.showThemeVariantsSettings$lambda$5$lambda$4(Function0.this);
                return showThemeVariantsSettings$lambda$5$lambda$4;
            }
        });
        themeVariantsSettings.updateItems(inflate, preferencesManager);
        BottomSheetWrapContentDialog bottomSheetWrapContentDialog = new BottomSheetWrapContentDialog();
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return bottomSheetWrapContentDialog.show(fragment, root);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showThemeVariantsSettings$lambda$5$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showThemeVariantsSettings$lambda$5$lambda$3(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showThemeVariantsSettings$lambda$5$lambda$4(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final boolean isDark(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
