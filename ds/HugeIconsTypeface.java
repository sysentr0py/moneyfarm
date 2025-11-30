package com.moneyfarm.ds;

import android.graphics.Typeface;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.ITypeface;
import com.moneyfarm.designSystem.R;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HugeIconsTypeface.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0005H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u0014\u0010\u001f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R\u0014\u0010!\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u0014\u0010#\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0014\u0010%\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007¨\u0006*"}, d2 = {"Lcom/moneyfarm/ds/HugeIconsTypeface;", "Lcom/mikepenz/iconics/typeface/ITypeface;", "<init>", "()V", "author", "", "getAuthor", "()Ljava/lang/String;", "characters", "", "", "getCharacters", "()Ljava/util/Map;", "description", "getDescription", "fontName", "getFontName", "fontRes", "", "getFontRes", "()I", "iconCount", "getIconCount", "icons", "", "getIcons", "()Ljava/util/List;", "icons$delegate", "Lkotlin/Lazy;", "license", "getLicense", "licenseUrl", "getLicenseUrl", "mappingPrefix", "getMappingPrefix", "url", "getUrl", "version", "getVersion", "getIcon", "Lcom/moneyfarm/ds/HugeIcons;", "key", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class HugeIconsTypeface implements ITypeface {
    public static final HugeIconsTypeface INSTANCE = new HugeIconsTypeface();
    private static final String author = "";
    private static final String description = "";
    private static final String fontName = "";
    private static final int fontRes = R.font.hgi_stroke_rounded;

    /* renamed from: icons$delegate, reason: from kotlin metadata */
    private static final Lazy icons = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ds.HugeIconsTypeface$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List icons_delegate$lambda$0;
            icons_delegate$lambda$0 = HugeIconsTypeface.icons_delegate$lambda$0();
            return icons_delegate$lambda$0;
        }
    });
    private static final String license = "";
    private static final String licenseUrl = "";
    private static final String mappingPrefix = "hgi";
    private static final String url = "";
    private static final String version = "";
    public static final int $stable = 8;

    private HugeIconsTypeface() {
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public Typeface getRawTypeface() {
        return ITypeface.DefaultImpls.getRawTypeface(this);
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getAuthor() {
        return author;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public Map<String, Character> getCharacters() {
        return HugeIcons.INSTANCE.getEntries();
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getDescription() {
        return description;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getFontName() {
        return fontName;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public int getFontRes() {
        return fontRes;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public int getIconCount() {
        return getCharacters().size();
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public List<String> getIcons() {
        return (List) icons.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List icons_delegate$lambda$0() {
        return CollectionsKt.toList(INSTANCE.getCharacters().keySet());
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getLicense() {
        return license;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getLicenseUrl() {
        return licenseUrl;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getMappingPrefix() {
        return mappingPrefix;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getUrl() {
        return url;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public String getVersion() {
        return version;
    }

    @Override // com.mikepenz.iconics.typeface.ITypeface
    public HugeIcons getIcon(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return HugeIcons.INSTANCE.getIcon(key);
    }
}
