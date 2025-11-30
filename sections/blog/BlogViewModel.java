package com.moneyfarm.sections.blog;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.data.legacy.BlogArticle;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.prof18.rssparser.RssParser;
import defpackage.getReadableAddress;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.Request;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: BlogViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u000b\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\f¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel;", "Lcom/moneyfarm/MfViewModel;", "rssParser", "Lcom/prof18/rssparser/RssParser;", "<init>", "(Lcom/prof18/rssparser/RssParser;)V", "mHtmlDocumentLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/blog/BlogViewModel$HtmlArticle;", "htmlDocumentLiveData", "Landroidx/lifecycle/LiveData;", "getHtmlDocumentLiveData", "()Landroidx/lifecycle/LiveData;", "mArticleListLiveData", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/legacy/BlogArticle;", "articleListLiveData", "getArticleListLiveData", "buildDocument", "", "blogArticle", "tokenizedCSS", "Lcom/moneyfarm/sections/blog/BlogViewModel$TokenizedCSS;", "fetchBlogArticles", "Companion", "TokenizedCSS", "HtmlDocument", "HtmlArticle", "DOMElement", "H1", "Category", "Author", "DotSepartor", HttpHeaders.DATE, "Content", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BlogViewModel extends MfViewModel {
    public static final String CSS_URL = "https://assets-cdn.moneyfarm.com/mobile/blog-article.css";
    private final MutableLiveData<LiveDataResult<List<BlogArticle>>> mArticleListLiveData;
    private final MutableLiveData<HtmlArticle> mHtmlDocumentLiveData;
    private final RssParser rssParser;
    public static final int $stable = 8;

    public BlogViewModel(RssParser rssParser) {
        Intrinsics.checkNotNullParameter(rssParser, "rssParser");
        this.rssParser = rssParser;
        this.mHtmlDocumentLiveData = new MutableLiveData<>();
        this.mArticleListLiveData = new MutableLiveData<>();
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$TokenizedCSS;", "", "headingColor", "", "bodyColor", "bodyLightColor", "accentColor", "linkColor", "backgroundColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "value", "getValue", "()Ljava/lang/String;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class TokenizedCSS {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String value;

        public /* synthetic */ TokenizedCSS(String str, String str2, String str3, String str4, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, str6);
        }

        private TokenizedCSS(String str, String str2, String str3, String str4, String str5, String str6) {
            this.value = "<style>\n   body {\n      color: " + str2 + ";\n      background: " + str6 + ";\n   }\n   h1, h2, .label {\n      color: " + str + ";\n   }\n     .author, .date, .dot-separator {\n      color: " + str3 + ";\n   }\n   a {\n      color: " + str5 + ";\n   }\n   ul li:before {\n      color: " + str4 + ";\n      background-color: " + str4 + ";\n   }\n</style>";
        }

        /* compiled from: BlogViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0002J@\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\f\u001a\u00020\t2\b\b\u0003\u0010\r\u001a\u00020\t2\b\b\u0003\u0010\u000e\u001a\u00020\t2\b\b\u0003\u0010\u000f\u001a\u00020\t2\b\b\u0003\u0010\u0010\u001a\u00020\t¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$TokenizedCSS$Companion;", "", "<init>", "()V", "colorToHex", "", "context", "Landroid/content/Context;", "res", "", OperatingSystem.JsonKeys.BUILD, "Lcom/moneyfarm/sections/blog/BlogViewModel$TokenizedCSS;", "headingColorRes", "bodyColorRes", "bodyLightColorRes", "linkColorRes", "accentColorRes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            private final String colorToHex(Context context, int res) {
                String hexString = Integer.toHexString(DSExtensionsKt.tokenToColor(context, res));
                Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                return "#" + StringsKt.takeLast(hexString, 6);
            }

            public static /* synthetic */ TokenizedCSS build$default(Companion companion, Context context, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
                if ((i6 & 2) != 0) {
                    i = R.color.TextTitleRegular;
                }
                int i7 = i;
                if ((i6 & 4) != 0) {
                    i2 = R.color.TextParagraphRegular;
                }
                int i8 = i2;
                if ((i6 & 8) != 0) {
                    i3 = R.color.TextParagraphLight;
                }
                int i9 = i3;
                if ((i6 & 16) != 0) {
                    i4 = R.color.AccentBaseSecondaryRegular;
                }
                int i10 = i4;
                if ((i6 & 32) != 0) {
                    i5 = R.color.AccentTokenPrimaryStrong;
                }
                return companion.build(context, i7, i8, i9, i10, i5);
            }

            public final TokenizedCSS build(Context context, int i, int i2, int i3, int i4, int i5) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new TokenizedCSS(colorToHex(context, i), colorToHex(context, i2), colorToHex(context, i3), colorToHex(context, i5), colorToHex(context, i4), colorToHex(context, android.R.color.transparent), null);
            }
        }

        public final String getValue() {
            return this.value;
        }
    }

    public final LiveData<HtmlArticle> getHtmlDocumentLiveData() {
        return this.mHtmlDocumentLiveData;
    }

    public final LiveData<LiveDataResult<List<BlogArticle>>> getArticleListLiveData() {
        return this.mArticleListLiveData;
    }

    public final void buildDocument(BlogArticle blogArticle, TokenizedCSS tokenizedCSS) {
        String str;
        Intrinsics.checkNotNullParameter(tokenizedCSS, "tokenizedCSS");
        if (blogArticle != null) {
            HtmlDocument htmlDocument = new HtmlDocument(CSS_URL, tokenizedCSS);
            String str2 = (String) CollectionsKt.firstOrNull((List) blogArticle.getCategories());
            if (str2 != null) {
                htmlDocument.add(new Category(str2));
            }
            String author = blogArticle.getAuthor();
            if (author != null) {
                htmlDocument.add(new Author(author));
                htmlDocument.add(new DotSepartor(" · "));
            }
            String formatDateLong = MfStringUtils.INSTANCE.formatDateLong(MfStringUtils.INSTANCE.getDateWithBlogTimeStamp(blogArticle.getPubDate()));
            if (formatDateLong != null) {
                htmlDocument.add(new Date(formatDateLong));
            }
            String title = blogArticle.getTitle();
            if (title != null) {
                htmlDocument.add(new H1(title));
            }
            String content = blogArticle.getContent();
            if (content == null) {
                content = "";
            }
            htmlDocument.add(new Content(content));
            str = htmlDocument.toString();
        } else {
            str = null;
        }
        this.mHtmlDocumentLiveData.setValue(new HtmlArticle(str, blogArticle != null ? blogArticle.getLink() : null, blogArticle != null ? blogArticle.getTitle() : null, blogArticle != null ? getReadableAddress.getUrlWithUTM(blogArticle) : null));
    }

    public final void fetchBlogArticles() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BlogViewModel$fetchBlogArticles$1(this, null), 3, null);
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\t\u0010\u0011\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$HtmlDocument;", "", "css", "", "tokenizedCSS", "Lcom/moneyfarm/sections/blog/BlogViewModel$TokenizedCSS;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/blog/BlogViewModel$TokenizedCSS;)V", ViewHierarchyNode.JsonKeys.CHILDREN, "", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "add", "", "child", "toString", "appendCss", "src", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class HtmlDocument {
        private final List<DOMElement> children;
        private final String css;
        private final TokenizedCSS tokenizedCSS;

        /* renamed from: component1, reason: from getter */
        private final String getCss() {
            return this.css;
        }

        /* renamed from: component2, reason: from getter */
        private final TokenizedCSS getTokenizedCSS() {
            return this.tokenizedCSS;
        }

        public static /* synthetic */ HtmlDocument copy$default(HtmlDocument htmlDocument, String str, TokenizedCSS tokenizedCSS, int i, Object obj) {
            if ((i & 1) != 0) {
                str = htmlDocument.css;
            }
            if ((i & 2) != 0) {
                tokenizedCSS = htmlDocument.tokenizedCSS;
            }
            return htmlDocument.copy(str, tokenizedCSS);
        }

        public final HtmlDocument copy(String css, TokenizedCSS tokenizedCSS) {
            Intrinsics.checkNotNullParameter(css, "css");
            Intrinsics.checkNotNullParameter(tokenizedCSS, "tokenizedCSS");
            return new HtmlDocument(css, tokenizedCSS);
        }

        public boolean equals(Object r5) {
            if (this == r5) {
                return true;
            }
            if (!(r5 instanceof HtmlDocument)) {
                return false;
            }
            HtmlDocument htmlDocument = (HtmlDocument) r5;
            return Intrinsics.areEqual(this.css, htmlDocument.css) && Intrinsics.areEqual(this.tokenizedCSS, htmlDocument.tokenizedCSS);
        }

        public int hashCode() {
            return (this.css.hashCode() * 31) + this.tokenizedCSS.hashCode();
        }

        public HtmlDocument(String css, TokenizedCSS tokenizedCSS) {
            Intrinsics.checkNotNullParameter(css, "css");
            Intrinsics.checkNotNullParameter(tokenizedCSS, "tokenizedCSS");
            this.css = css;
            this.tokenizedCSS = tokenizedCSS;
            this.children = new ArrayList();
        }

        public final void add(DOMElement child) {
            Intrinsics.checkNotNullParameter(child, "child");
            this.children.add(child);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("<!DOCTYPE html><html><head><meta charset=\"UTF-8\"><meta name=\"viewport\" content=\"initial-scale=1.0, width=device-width\">");
            sb.append(appendCss(this.css));
            sb.append(appendCss("https://fonts.googleapis.com/css?family=Inter:400,600&display=swap"));
            sb.append(this.tokenizedCSS.getValue());
            sb.append("</head><body>");
            Iterator<T> it = this.children.iterator();
            while (it.hasNext()) {
                sb.append(((DOMElement) it.next()).toString());
            }
            sb.append("</body></html>");
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "with(...)");
            return sb2;
        }

        private final String appendCss(String src) {
            return "<link href=\"" + src + "\" rel=\"stylesheet\">";
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$HtmlArticle;", "", "html", "", "articleUrl", "title", "marketingArticleUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHtml", "()Ljava/lang/String;", "getArticleUrl", "getTitle", "getMarketingArticleUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class HtmlArticle {
        public static final int $stable = 0;
        private final String articleUrl;
        private final String html;
        private final String marketingArticleUrl;
        private final String title;

        public static /* synthetic */ HtmlArticle copy$default(HtmlArticle htmlArticle, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = htmlArticle.html;
            }
            if ((i & 2) != 0) {
                str2 = htmlArticle.articleUrl;
            }
            if ((i & 4) != 0) {
                str3 = htmlArticle.title;
            }
            if ((i & 8) != 0) {
                str4 = htmlArticle.marketingArticleUrl;
            }
            return htmlArticle.copy(str, str2, str3, str4);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHtml() {
            return this.html;
        }

        /* renamed from: component2, reason: from getter */
        public final String getArticleUrl() {
            return this.articleUrl;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final String getMarketingArticleUrl() {
            return this.marketingArticleUrl;
        }

        public final HtmlArticle copy(String html, String articleUrl, String title, String marketingArticleUrl) {
            return new HtmlArticle(html, articleUrl, title, marketingArticleUrl);
        }

        public boolean equals(Object r5) {
            if (this == r5) {
                return true;
            }
            if (!(r5 instanceof HtmlArticle)) {
                return false;
            }
            HtmlArticle htmlArticle = (HtmlArticle) r5;
            return Intrinsics.areEqual(this.html, htmlArticle.html) && Intrinsics.areEqual(this.articleUrl, htmlArticle.articleUrl) && Intrinsics.areEqual(this.title, htmlArticle.title) && Intrinsics.areEqual(this.marketingArticleUrl, htmlArticle.marketingArticleUrl);
        }

        public int hashCode() {
            String str = this.html;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.articleUrl;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.marketingArticleUrl;
            return hashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            return "HtmlArticle(html=" + this.html + ", articleUrl=" + this.articleUrl + ", title=" + this.title + ", marketingArticleUrl=" + this.marketingArticleUrl + ")";
        }

        public HtmlArticle(String str, String str2, String str3, String str4) {
            this.html = str;
            this.articleUrl = str2;
            this.title = str3;
            this.marketingArticleUrl = str4;
        }

        public final String getArticleUrl() {
            return this.articleUrl;
        }

        public final String getHtml() {
            return this.html;
        }

        public final String getMarketingArticleUrl() {
            return this.marketingArticleUrl;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\"\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "", "tag", "", "id", "classes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getId", "getClasses", "toString", "content", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class DOMElement {
        private final String classes;
        private final String id;
        private final String tag;

        public DOMElement(String str, String str2, String str3) {
            this.tag = str;
            this.id = str2;
            this.classes = str3;
        }

        public /* synthetic */ DOMElement(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getClasses() {
            return this.classes;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTag() {
            return this.tag;
        }

        protected final String toString(String content) {
            String str;
            Intrinsics.checkNotNullParameter(content, "content");
            if (this.tag == null) {
                return content;
            }
            String str2 = this.id;
            String str3 = "";
            if (str2 != null) {
                str = "id=\"" + str2 + "\"";
            } else {
                str = "";
            }
            String str4 = this.classes;
            if (str4 != null) {
                str3 = " class=\"" + str4 + "\"";
            }
            String str5 = this.tag;
            return "<" + str5 + StringUtils.SPACE + str + StringUtils.SPACE + str3 + ">" + content + "</" + str5 + ">";
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$H1;", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class H1 extends DOMElement {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H1(String text) {
            super("h1", null, null, 6, null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public String toString() {
            return super.toString(this.text);
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$Category;", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Category extends DOMElement {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Category(String text) {
            super("span", null, "label", 2, null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public String toString() {
            return super.toString(this.text);
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$Author;", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Author extends DOMElement {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Author(String text) {
            super("span", null, "author", 2, null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public String toString() {
            return super.toString(this.text);
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$DotSepartor;", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DotSepartor extends DOMElement {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DotSepartor(String text) {
            super("span", null, "dot-separator", 2, null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public String toString() {
            return super.toString(this.text);
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$Date;", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Date extends DOMElement {
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Date(String text) {
            super("span", null, StringLookupFactory.KEY_DATE, 2, null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public String toString() {
            return super.toString(this.text);
        }
    }

    /* compiled from: BlogViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/blog/BlogViewModel$Content;", "Lcom/moneyfarm/sections/blog/BlogViewModel$DOMElement;", "html", "", "<init>", "(Ljava/lang/String;)V", "getHtml", "()Ljava/lang/String;", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Content extends DOMElement {
        private final String html;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Content(String html) {
            super(null, null, null, 6, null);
            Intrinsics.checkNotNullParameter(html, "html");
            this.html = html;
        }

        public final String getHtml() {
            return this.html;
        }

        public String toString() {
            return super.toString(this.html);
        }
    }
}
